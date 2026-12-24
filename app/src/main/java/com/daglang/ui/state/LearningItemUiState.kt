package com.daglang.ui.state

import com.daglang.core.model.learningitem.LearningItem

sealed interface LearningItemUiState {
    data object Loading : LearningItemUiState

    data class Success(
        val items: List<LearningItem>,
    ) : LearningItemUiState

    data class Error(
        val message: String,
    ) : LearningItemUiState
}
