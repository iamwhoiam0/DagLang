package com.daglang.ui.state

import com.daglang.core.model.exercise.ExerciseSession

sealed interface LessonUiState {
    data object Loading : LessonUiState

    data object Empty : LessonUiState

    data class Exercise(
        val session: ExerciseSession,
        val selectedOption: String? = null,
    ) : LessonUiState {
        /** Выбранный вариант сразу считается ответом. */
        val isAnswered: Boolean get() = selectedOption != null
    }

    data class Finished(
        val mistakeCount: Int,
        val isProgressSaved: Boolean,
    ) : LessonUiState

    data class Error(
        val message: String,
    ) : LessonUiState
}
