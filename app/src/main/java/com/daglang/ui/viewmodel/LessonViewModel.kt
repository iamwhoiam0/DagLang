package com.daglang.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.daglang.core.domain.usecase.exercise.CreateChoiceQuestionsUseCase
import com.daglang.core.domain.usecase.learningitem.GetLearningItemsByLessonIdUseCase
import com.daglang.core.model.exercise.ExerciseSession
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
        private val createQuestions: CreateChoiceQuestionsUseCase,
    ) : ViewModel() {
        private val _uiState = MutableStateFlow<LessonUiState>(LessonUiState.Loading)
        val uiState: StateFlow<LessonUiState> = _uiState.asStateFlow()

        private var loadingJob: Job? = null

        /** Повторный вызов (например, после поворота экрана) не сбрасывает начатый урок. */
        @Suppress("TooGenericExceptionCaught")
        fun loadLesson(lessonId: Long) {
            val isStarted = _uiState.value !is LessonUiState.Loading && _uiState.value !is LessonUiState.Error
            if (isStarted || loadingJob?.isActive == true) return

            loadingJob =
                viewModelScope.launch {
                    _uiState.value = LessonUiState.Loading

                    try {
                        val questions = createQuestions(getLearningItems(lessonId))
                        _uiState.value =
                            if (questions.isEmpty()) {
                                LessonUiState.Empty
                            } else {
                                LessonUiState.Exercise(ExerciseSession(questions))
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

            if (!state.isChecked) {
                _uiState.value = state.copy(selectedOption = option)
            }
        }

        fun checkAnswer() {
            val state = _uiState.value as? LessonUiState.Exercise ?: return

            if (state.selectedOption != null) {
                _uiState.value = state.copy(isChecked = true)
            }
        }

        fun continueLesson() {
            val state = _uiState.value as? LessonUiState.Exercise ?: return
            val question = state.session.currentQuestion

            if (state.isChecked && question != null) {
                val session = state.session.next(isCorrect = state.selectedOption == question.correctAnswer)

                _uiState.value =
                    if (session.currentQuestion == null) {
                        LessonUiState.Finished(session.mistakeCount)
                    } else {
                        LessonUiState.Exercise(session)
                    }
            }
        }
    }
