package com.daglang.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.daglang.core.model.exercise.ChoiceQuestion
import com.daglang.ui.theme.successColor

private const val SUCCESS_BACKGROUND_ALPHA = 0.14f

private enum class OptionState { NEUTRAL, CORRECT, WRONG }

@Composable
fun ChoiceContent(
    question: ChoiceQuestion,
    selectedOption: String?,
    onOptionClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "ВЫБЕРИТЕ ПЕРЕВОД",
            style = MaterialTheme.typography.labelLarge,
            color = colors.onSurfaceVariant,
        )

        Text(
            text = question.prompt,
            style = MaterialTheme.typography.headlineMedium,
            color = colors.onSurface,
        )

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            question.options.forEach { option ->
                AnswerOption(
                    text = option,
                    state = optionState(question, option, selectedOption),
                    isSelected = option == selectedOption,
                    enabled = selectedOption == null,
                    onClick = { onOptionClick(option) },
                )
            }
        }

        selectedOption?.let { AnswerFeedback(question = question, selectedOption = it) }
    }
}

private fun optionState(
    question: ChoiceQuestion,
    option: String,
    selectedOption: String?,
): OptionState =
    when {
        selectedOption == null -> OptionState.NEUTRAL
        option == question.correctAnswer -> OptionState.CORRECT
        option == selectedOption -> OptionState.WRONG
        else -> OptionState.NEUTRAL
    }

@Composable
private fun AnswerFeedback(
    question: ChoiceQuestion,
    selectedOption: String,
) {
    val isCorrect = selectedOption == question.correctAnswer

    Text(
        text =
            if (isCorrect) {
                "✓ Верно! Отличная работа."
            } else {
                "✕ Правильный ответ: ${question.correctAnswer}. Повторим чуть позже."
            },
        style = MaterialTheme.typography.bodyLarge,
        color = if (isCorrect) MaterialTheme.successColor else MaterialTheme.colorScheme.error,
    )
}

@Composable
private fun AnswerOption(
    text: String,
    state: OptionState,
    isSelected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val success = MaterialTheme.successColor
    val (marker, accent, container) =
        when (state) {
            OptionState.NEUTRAL -> Triple("", colors.outlineVariant, colors.surface)
            OptionState.CORRECT -> Triple("✓", success, success.copy(alpha = SUCCESS_BACKGROUND_ALPHA))
            OptionState.WRONG -> Triple("✕", colors.error, colors.errorContainer)
        }

    Card(
        onClick = onClick,
        enabled = enabled,
        shape = MaterialTheme.shapes.large,
        // Без disabledContainerColor подсветка пропадала бы после ответа.
        colors = CardDefaults.cardColors(containerColor = container, disabledContainerColor = container),
        border = BorderStroke(1.dp, accent),
        modifier =
            Modifier
                .fillMaxWidth()
                .semantics { selected = isSelected },
    ) {
        OptionLabel(marker = marker, markerColor = accent, text = text)
    }
}

@Composable
private fun OptionLabel(
    marker: String,
    markerColor: Color,
    text: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = marker,
            style = MaterialTheme.typography.titleLarge,
            color = markerColor,
        )
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}
