package com.daglang.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.daglang.core.domain.usecase.course.GetDefaultCourseMapUseCase
import com.daglang.core.domain.usecase.progress.GetCompletedLessonIdsUseCase
import com.daglang.core.domain.usecase.progress.GetStudyStatsUseCase
import com.daglang.core.domain.usecase.review.GetReviewItemIdsUseCase
import com.daglang.ui.state.CourseMapUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class CourseMapViewModel
    @Inject
    constructor(
        private val getDefaultCourseMap: GetDefaultCourseMapUseCase,
        private val getCompletedLessonIds: GetCompletedLessonIdsUseCase,
        private val getReviewItemIds: GetReviewItemIdsUseCase,
        private val getStudyStats: GetStudyStatsUseCase,
    ) : ViewModel() {
        private val _uiState = MutableStateFlow<CourseMapUiState>(CourseMapUiState.Loading)
        val uiState: StateFlow<CourseMapUiState> = _uiState.asStateFlow()

        @Suppress("TooGenericExceptionCaught")
        fun loadCourseMap() {
            viewModelScope.launch {
                // При возврате на экран карта остаётся видимой, пока обновляется прогресс.
                if (_uiState.value !is CourseMapUiState.Success) {
                    _uiState.value = CourseMapUiState.Loading
                }

                try {
                    val courseMap = getDefaultCourseMap()
                    _uiState.value =
                        if (courseMap == null) {
                            CourseMapUiState.Empty
                        } else {
                            CourseMapUiState.Success(
                                courseMap = courseMap,
                                completedLessonIds = getCompletedLessonIds(),
                                reviewCount = getReviewItemIds().size,
                                stats = getStudyStats(),
                            )
                        }
                } catch (exception: CancellationException) {
                    throw exception
                } catch (exception: Exception) {
                    _uiState.value = CourseMapUiState.Error(exception.message ?: "Не удалось загрузить курс")
                }
            }
        }
    }
