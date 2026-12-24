package com.daglang.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.daglang.core.model.exercise.ChoiceQuestion
import com.daglang.ui.state.LessonUiState

@Composable
fun ChoiceExercise(
    state: LessonUiState.Exercise,
    onOptionClick: (String) -> Unit,
    onCheckClick: () -> Unit,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val question = state.session.currentQuestion ?: return

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        LinearProgressIndicator(
            progress = { state.session.completedCount.toFloat() / state.session.totalCount },
            modifier = Modifier.fillMaxWidth(),
        )

        QuestionContent(
            question = question,
            state = state,
            onOptionClick = onOptionClick,
            modifier = Modifier.weight(1f),
        )

        Button(
            onClick = if (state.isChecked) onContinueClick else onCheckClick,
            enabled = state.selectedOption != null,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(if (state.isChecked) "Дальше" else "Проверить")
        }
    }
}

@Composable
private fun QuestionContent(
    question: ChoiceQuestion,
    state: LessonUiState.Exercise,
    onOptionClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Выберите перевод")

        Text(
            text = question.prompt,
            style = MaterialTheme.typography.headlineMedium,
        )

        question.options.forEach { option ->
            val isSelected = option == state.selectedOption
            // Верно и неверно отмечаются не только цветом, но и знаком.
            val mark =
                when {
                    !state.isChecked -> ""
                    option == question.correctAnswer -> "✓ "
                    isSelected -> "✗ "
                    else -> ""
                }

            AnswerOption(
                text = mark + option,
                isSelected = isSelected,
                onClick = { onOptionClick(option) },
            )
        }

        if (state.isChecked) {
            val isCorrect = state.selectedOption == question.correctAnswer
            Text(if (isCorrect) "Верно!" else "Правильный ответ: ${question.correctAnswer}. Повторим чуть позже.")
        }
    }
}

@Composable
private fun AnswerOption(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme

    OutlinedCard(
        onClick = onClick,
        border = BorderStroke(2.dp, if (isSelected) colors.primary else colors.outlineVariant),
        modifier =
            Modifier
                .fillMaxWidth()
                .semantics { selected = isSelected },
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(16.dp),
        )
    }
}
