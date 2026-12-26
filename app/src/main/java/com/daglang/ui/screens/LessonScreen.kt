package com.daglang.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daglang.ui.components.ErrorContent
import com.daglang.ui.state.LessonUiState

@Composable
fun LessonScreen(
    uiState: LessonUiState,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    onOptionClick: (String) -> Unit,
    onWordPick: (Int) -> Unit,
    onWordRemove: (Int) -> Unit,
    onCheckClick: () -> Unit,
    onContinueClick: () -> Unit,
) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TextButton(
            onClick = onBackClick,
            modifier = Modifier.align(Alignment.Start),
        ) {
            Text("✕ Выйти")
        }

        val contentModifier = Modifier.fillMaxWidth().weight(1f)

        when (uiState) {
            LessonUiState.Loading -> CircularProgressIndicator()

            LessonUiState.Empty -> Text("Пока нет заданий")

            is LessonUiState.Exercise ->
                ExerciseStep(
                    state = uiState,
                    onOptionClick = onOptionClick,
                    onWordPick = onWordPick,
                    onWordRemove = onWordRemove,
                    onCheckClick = onCheckClick,
                    onContinueClick = onContinueClick,
                    modifier = contentModifier,
                )

            is LessonUiState.Finished ->
                LessonResult(
                    mistakeCount = uiState.mistakeCount,
                    earnedXp = uiState.earnedXp,
                    isReview = uiState.isReview,
                    onDoneClick = onBackClick,
                    modifier = contentModifier,
                )

            is LessonUiState.Error ->
                ErrorContent(
                    message = uiState.message,
                    onRetryClick = onRetryClick,
                    modifier = contentModifier,
                )
        }
    }
}
