
package com.daglang.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.daglang.ui.viewmodel.LearningItemViewModel

@Composable
fun HomeRoute(
    onAboutClick: () -> Unit,
    viewModel: LearningItemViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadLearningItems(1L)
    }

    HomeScreen(
        uiState = uiState,
        onAboutClick = onAboutClick,
        onRetryClick = {
            viewModel.loadLearningItems(1L)
        },
    )
}