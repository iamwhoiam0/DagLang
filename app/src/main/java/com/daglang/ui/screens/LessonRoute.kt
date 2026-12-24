package com.daglang.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.daglang.ui.viewmodel.LearningItemViewModel

@Composable
fun LessonRoute(
    lessonId: Long,
    onBackClick: () -> Unit,
    viewModel: LearningItemViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(lessonId) {
        viewModel.loadLearningItems(lessonId)
    }

    LessonScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onRetryClick = { viewModel.loadLearningItems(lessonId) },
    )
}
