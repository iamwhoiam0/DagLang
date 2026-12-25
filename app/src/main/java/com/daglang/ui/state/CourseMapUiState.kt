package com.daglang.ui.state

import com.daglang.core.model.CourseMap
import com.daglang.core.model.progress.StudyStats

sealed interface CourseMapUiState {
    data object Loading : CourseMapUiState

    data object Empty : CourseMapUiState

    data class Success(
        val courseMap: CourseMap,
        val completedLessonIds: Set<Long>,
        val reviewCount: Int,
        val stats: StudyStats,
    ) : CourseMapUiState

    data class Error(
        val message: String,
    ) : CourseMapUiState
}
