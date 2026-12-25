package com.daglang.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.daglang.ui.viewmodel.CourseMapViewModel

@Composable
fun HomeRoute(
    onLessonClick: (Long) -> Unit,
    onReviewClick: () -> Unit,
    onAboutClick: () -> Unit,
    viewModel: CourseMapViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadCourseMap()
    }

    HomeScreen(
        uiState = uiState,
        onLessonClick = onLessonClick,
        onReviewClick = onReviewClick,
        onAboutClick = onAboutClick,
        onRetryClick = viewModel::loadCourseMap,
    )
}
