package com.daglang.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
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

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        LinearProgressIndicator(
            progress = { state.session.completedCount.toFloat() / state.session.totalCount },
            modifier = Modifier.fillMaxWidth(),
        )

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
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Проверить")
            }
        } else if (step is NewWord || state.isAnswered) {
            Button(
                onClick = onContinueClick,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Далее")
            }
        }
    }
}
