package com.daglang.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.daglang.core.domain.usecase.exercise.CreateLessonStepsUseCase
import com.daglang.core.domain.usecase.learningitem.GetLearningItemsByLessonIdUseCase
import com.daglang.core.domain.usecase.progress.CompleteLessonUseCase
import com.daglang.core.domain.usecase.review.AddToReviewUseCase
import com.daglang.core.domain.usecase.review.GetReviewStepsUseCase
import com.daglang.core.domain.usecase.review.RemoveFromReviewUseCase
import com.daglang.core.model.exercise.ChoiceQuestion
import com.daglang.core.model.exercise.ExerciseSession
import com.daglang.core.model.exercise.SentenceTask
import com.daglang.ui.state.LessonUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class LessonViewModel
    @Inject
    constructor(
        private val getLearningItems: GetLearningItemsByLessonIdUseCase,
        private val createSteps: CreateLessonStepsUseCase,
        private val completeLesson: CompleteLessonUseCase,
        private val getReviewSteps: GetReviewStepsUseCase,
        private val addToReview: AddToReviewUseCase,
        private val removeFromReview: RemoveFromReviewUseCase,
    ) : ViewModel() {
        private val _uiState = MutableStateFlow<LessonUiState>(LessonUiState.Loading)
        val uiState: StateFlow<LessonUiState> = _uiState.asStateFlow()

        private var loadingJob: Job? = null
        private var savingJob: Job? = null
        /** null означает режим повторения ошибок. */
        private var currentLessonId: Long? = null
        private val reviewedIds = mutableSetOf<Long>()
        private val mistakenIds = mutableSetOf<Long>()

        /** Повторный вызов (например, после поворота экрана) не сбрасывает начатый урок. */
        @Suppress("TooGenericExceptionCaught")
        fun loadLesson(lessonId: Long?) {
            val isStarted = _uiState.value !is LessonUiState.Loading && _uiState.value !is LessonUiState.Error
            if (isStarted || loadingJob?.isActive == true) return

            currentLessonId = lessonId
            loadingJob =
                viewModelScope.launch {
                    _uiState.value = LessonUiState.Loading

                    try {
                        val steps =
                            if (lessonId == null) getReviewSteps() else createSteps(getLearningItems(lessonId))
                        reviewedIds.clear()
                        mistakenIds.clear()
                        reviewedIds.addAll(steps.map { it.itemId })
                        _uiState.value =
                            if (steps.isEmpty()) {
                                LessonUiState.Empty
                            } else {
                                LessonUiState.Exercise(ExerciseSession(steps))
                            }
                    } catch (exception: CancellationException) {
                        throw exception
                    } catch (exception: Exception) {
                        _uiState.value = LessonUiState.Error(exception.message ?: "Не удалось загрузить урок")
                    }
                }
        }

        fun selectOption(option: String) {
            val state = _uiState.value as? LessonUiState.Exercise ?: return

            if (state.session.currentStep is ChoiceQuestion && !state.isAnswered) {
                _uiState.value = state.copy(selectedOption = option)
            }
        }

        fun pickWord(index: Int) {
            val state = _uiState.value as? LessonUiState.Exercise ?: return

            if (state.session.currentStep is SentenceTask && !state.isAnswered && index !in state.pickedWords) {
                _uiState.value = state.copy(pickedWords = state.pickedWords + index)
            }
        }

        fun removeWord(index: Int) {
            val state = _uiState.value as? LessonUiState.Exercise ?: return

            if (!state.isAnswered) {
                _uiState.value = state.copy(pickedWords = state.pickedWords - index)
            }
        }

        fun checkSentence() {
            val state = _uiState.value as? LessonUiState.Exercise ?: return

            if (state.canCheckSentence) {
                _uiState.value = state.copy(isSentenceChecked = true)
            }
        }

        fun continueLesson() {
            val state = _uiState.value as? LessonUiState.Exercise ?: return
            val isCorrect = state.isCorrect

            if (isCorrect != null) {
                if (!isCorrect) {
                    state.session.currentStep?.let { rememberMistake(it.itemId) }
                }
                val session = state.session.next(isCorrect)

                if (session.currentStep == null) {
                    finishLesson(session.mistakeCount)
                } else {
                    _uiState.value = LessonUiState.Exercise(session)
                }
            }
        }

        /** Ошибка сохраняется сразу, чтобы не потеряться при выходе из урока. */
        @Suppress("TooGenericExceptionCaught")
        private fun rememberMistake(itemId: Long) {
            mistakenIds.add(itemId)
            viewModelScope.launch {
                try {
                    addToReview(itemId)
                } catch (exception: CancellationException) {
                    throw exception
                } catch (exception: Exception) {
                    Log.e("LessonViewModel", "Failed to save mistake", exception)
                }
            }
        }

        /** Итог показывается после записи прогресса, чтобы карта курса сразу увидела отметку. */
        @Suppress("TooGenericExceptionCaught")
        private fun finishLesson(mistakeCount: Int) {
            if (savingJob?.isActive == true) return

            savingJob =
                viewModelScope.launch {
                    val isSaved =
                        try {
                            saveResult()
                            true
                        } catch (exception: CancellationException) {
                            throw exception
                        } catch (exception: Exception) {
                            Log.e("LessonViewModel", "Failed to save progress", exception)
                            false
                        }

                    _uiState.value =
                        LessonUiState.Finished(mistakeCount, isSaved, isReview = currentLessonId == null)
                }
        }

        private suspend fun saveResult() {
            val lessonId = currentLessonId

            if (lessonId == null) {
                // Слова без ошибок на этом повторении выучены и уходят из списка.
                removeFromReview(reviewedIds - mistakenIds)
            } else {
                completeLesson(lessonId)
            }
        }
    }
