package com.daglang.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daglang.core.model.exercise.ChoiceQuestion
import com.daglang.core.model.exercise.NewWord
import com.daglang.core.model.exercise.SentenceTask
import com.daglang.ui.state.LessonUiState

@Composable
fun ExerciseStep(
    state: LessonUiState.Exercise,
    onOptionClick: (String) -> Unit,
    onWordPick: (Int) -> Unit,
    onWordRemove: (Int) -> Unit,
    onCheckClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val step = state.session.currentStep ?: return
    val progress =
        (
            state.session.completedCount.toFloat() / state.session.totalCount.coerceAtLeast(1)
        ).coerceIn(0f, 1f)

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "ПРОГРЕСС УРОКА",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = "${state.session.completedCount + 1} из ${state.session.totalCount}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().heightIn(min = 6.dp),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
            )
        }

        val contentModifier = Modifier.fillMaxWidth().weight(1f)

        when (step) {
            is NewWord -> NewWordContent(newWord = step, modifier = contentModifier)

            is ChoiceQuestion ->
                ChoiceContent(
                    question = step,
                    selectedOption = state.selectedOption,
                    onOptionClick = onOptionClick,
                    modifier = contentModifier,
                )

            is SentenceTask ->
                SentenceContent(
                    task = step,
                    pickedWords = state.pickedWords,
                    isCorrect = state.isCorrect,
                    onWordPick = onWordPick,
                    onWordRemove = onWordRemove,
                    modifier = contentModifier,
                )
        }

        // Предложение проверяется кнопкой, в выборе перевода ответом служит нажатие на вариант.
        if (step is SentenceTask && !state.isAnswered) {
            Button(
                onClick = onCheckClick,
                enabled = state.canCheckSentence,
                modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
            ) {
                Text("Проверить")
            }
        } else if (step is NewWord || state.isAnswered) {
            Button(
                onClick = onContinueClick,
                modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
            ) {
                Text("Далее")
            }
        }
    }
}
