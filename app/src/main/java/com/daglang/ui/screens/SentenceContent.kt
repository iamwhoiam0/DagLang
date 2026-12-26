package com.daglang.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daglang.core.model.exercise.SentenceTask
import com.daglang.ui.theme.successColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SentenceContent(
    task: SentenceTask,
    pickedWords: List<Int>,
    isCorrect: Boolean?,
    onWordPick: (Int) -> Unit,
    onWordRemove: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Соберите предложение")

        Text(
            text = task.prompt,
            style = MaterialTheme.typography.headlineSmall,
        )

        // Собранный ответ: нажатие возвращает слово в банк.
        FlowRow(
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            pickedWords.forEach { index ->
                Button(
                    onClick = { onWordRemove(index) },
                    enabled = isCorrect == null,
                ) {
                    Text(task.words[index])
                }
            }
        }

        HorizontalDivider()

        // Банк слов: использованные остаются на месте, чтобы кнопки не прыгали.
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            task.words.forEachIndexed { index, word ->
                OutlinedButton(
                    onClick = { onWordPick(index) },
                    enabled = index !in pickedWords,
                ) {
                    Text(word)
                }
            }
        }

        if (isCorrect != null) {
            val correctSentence = task.answer.joinToString(" ")
            Text(
                text = if (isCorrect) "✓ Верно!" else "✗ Правильно: $correctSentence. Повторим чуть позже.",
                color = if (isCorrect) MaterialTheme.successColor else MaterialTheme.colorScheme.error,
            )
        }
    }
}
