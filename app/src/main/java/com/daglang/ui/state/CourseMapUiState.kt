package com.daglang.ui.state

import com.daglang.core.model.CourseMap

sealed interface CourseMapUiState {
    data object Loading : CourseMapUiState

    data object Empty : CourseMapUiState

    data class Success(
        val courseMap: CourseMap,
        val completedLessonIds: Set<Long>,
        val reviewCount: Int,
    ) : CourseMapUiState

    data class Error(
        val message: String,
    ) : CourseMapUiState
}
