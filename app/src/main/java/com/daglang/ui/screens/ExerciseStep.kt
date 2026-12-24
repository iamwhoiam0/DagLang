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
import com.daglang.ui.state.LessonUiState

@Composable
fun ExerciseStep(
    state: LessonUiState.Exercise,
    onOptionClick: (String) -> Unit,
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
        }

        // На задании кнопка появляется только после ответа.
        if (step is NewWord || state.isAnswered) {
            Button(
                onClick = onContinueClick,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Далее")
            }
        }
    }
}
