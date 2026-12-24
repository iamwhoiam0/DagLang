package com.daglang.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.daglang.core.domain.usecase.course.GetDefaultCourseMapUseCase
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
    ) : ViewModel() {
        private val _uiState = MutableStateFlow<CourseMapUiState>(CourseMapUiState.Loading)
        val uiState: StateFlow<CourseMapUiState> = _uiState.asStateFlow()

        @Suppress("TooGenericExceptionCaught")
        fun loadCourseMap() {
            viewModelScope.launch {
                _uiState.value = CourseMapUiState.Loading

                try {
                    val courseMap = getDefaultCourseMap()
                    _uiState.value =
                        if (courseMap == null) CourseMapUiState.Empty else CourseMapUiState.Success(courseMap)
                } catch (exception: CancellationException) {
                    throw exception
                } catch (exception: Exception) {
                    _uiState.value = CourseMapUiState.Error(exception.message ?: "Не удалось загрузить курс")
                }
            }
        }
    }
