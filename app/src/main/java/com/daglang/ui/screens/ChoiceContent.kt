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
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.daglang.core.model.exercise.ChoiceQuestion

@Composable
fun ChoiceContent(
    question: ChoiceQuestion,
    selectedOption: String?,
    onOptionClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val isAnswered = selectedOption != null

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
                val isSelected = option == selectedOption
                val isCorrectAnswer = option == question.correctAnswer
                val isCorrectSelection = isSelected && isCorrectAnswer
                val isWrongSelection = isSelected && !isCorrectAnswer

                val marker = when {
                    isCorrectSelection || (isAnswered && isCorrectAnswer) -> "✓"
                    isWrongSelection -> "✕"
                    else -> null
                }
                val markerColor = when {
                    isCorrectSelection || (isAnswered && isCorrectAnswer) -> colors.primary
                    isWrongSelection -> colors.error
                    else -> colors.onSurfaceVariant
                }
                val containerColor = when {
                    isCorrectSelection -> colors.primaryContainer
                    isWrongSelection -> colors.errorContainer
                    isAnswered && isCorrectAnswer -> colors.primaryContainer.copy(alpha = 0.55f)
                    else -> colors.surface
                }
                val borderColor = when {
                    isCorrectSelection -> colors.primary
                    isWrongSelection -> colors.error
                    isAnswered && isCorrectAnswer -> colors.primary
                    else -> colors.outlineVariant
                }

                AnswerOption(
                    text = option,
                    marker = marker,
                    markerColor = markerColor,
                    containerColor = containerColor,
                    borderColor = borderColor,
                    enabled = !isAnswered,
                    isSelected = isSelected,
                    onClick = { onOptionClick(option) },
                )
            }
        }

        if (selectedOption != null) {
            val isCorrect = selectedOption == question.correctAnswer
            Text(
                text = if (isCorrect) {
                    "✓ Верно! Отличная работа."
                } else {
                    "✕ Правильный ответ: ${question.correctAnswer}. Повторим чуть позже."
                },
                style = MaterialTheme.typography.bodyLarge,
                color = if (isCorrect) colors.primary else colors.error,
            )
        }
    }
}

@Composable
private fun AnswerOption(
    text: String,
    marker: String?,
    markerColor: androidx.compose.ui.graphics.Color,
    containerColor: androidx.compose.ui.graphics.Color,
    borderColor: androidx.compose.ui.graphics.Color,
    enabled: Boolean,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    Card(
        onClick = onClick,
        enabled = enabled,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .semantics { selected = isSelected },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = marker.orEmpty(),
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
}
