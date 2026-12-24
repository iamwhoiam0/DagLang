package com.daglang.ui.state

import com.daglang.core.model.exercise.ExerciseSession

sealed interface LessonUiState {
    data object Loading : LessonUiState

    data object Empty : LessonUiState

    data class Exercise(
        val session: ExerciseSession,
        val selectedOption: String? = null,
        val isChecked: Boolean = false,
    ) : LessonUiState

    data class Finished(
        val mistakeCount: Int,
        val isProgressSaved: Boolean,
    ) : LessonUiState

    data class Error(
        val message: String,
    ) : LessonUiState
}
