package com.daglang.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.daglang.core.domain.usecase.learningitem.GetLearningItemsByLessonIdUseCase
import com.daglang.ui.state.LearningItemUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class LearningItemViewModel
    @Inject
    constructor(
        private val getLearningItemsByLessonIdUseCase: GetLearningItemsByLessonIdUseCase,
    ) : ViewModel() {
        private val _uiState =
            MutableStateFlow<LearningItemUiState>(
                LearningItemUiState.Loading,
            )

        val uiState: StateFlow<LearningItemUiState> = _uiState.asStateFlow()

        // Любая ошибка загрузки показывается на экране; отмена корутины пробрасывается дальше (ADR-7).
        @Suppress("TooGenericExceptionCaught")
        fun loadLearningItems(lessonId: Long) {
            viewModelScope.launch {
                _uiState.value = LearningItemUiState.Loading

                try {
                    val items = getLearningItemsByLessonIdUseCase(lessonId)
                    _uiState.value = LearningItemUiState.Success(items)
                } catch (exception: CancellationException) {
                    throw exception
                } catch (exception: Exception) {
                    _uiState.value =
                        LearningItemUiState.Error(
                            exception.message ?: "Не удалось загрузить учебные данные",
                        )
                }
            }
        }
    }
