package com.daglang.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.daglang.ui.viewmodel.LessonViewModel

@Composable
fun LessonRoute(
    lessonId: Long?,
    onBackClick: () -> Unit,
    viewModel: LessonViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(lessonId) {
        viewModel.loadLesson(lessonId)
    }

    LessonScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onRetryClick = { viewModel.loadLesson(lessonId) },
        onOptionClick = viewModel::selectOption,
        onWordPick = viewModel::pickWord,
        onWordRemove = viewModel::removeWord,
        onCheckClick = viewModel::checkSentence,
        onContinueClick = viewModel::continueLesson,
    )
}
