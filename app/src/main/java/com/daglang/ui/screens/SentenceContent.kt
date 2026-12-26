package com.daglang.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daglang.core.model.exercise.SentenceTask
import com.daglang.ui.theme.successColor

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
        SectionLabel("СОБЕРИТЕ ПРЕДЛОЖЕНИЕ")
        Text(
            text = task.prompt,
            style = MaterialTheme.typography.headlineSmall,
        )
        AnswerArea(task = task, pickedWords = pickedWords, isCorrect = isCorrect, onWordRemove = onWordRemove)
        WordBank(words = task.words, pickedWords = pickedWords, onWordPick = onWordPick)
        isCorrect?.let { SentenceFeedback(task = task, isCorrect = it) }
    }
}

/** Собранный ответ: нажатие возвращает слово в банк. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AnswerArea(
    task: SentenceTask,
    pickedWords: List<Int>,
    isCorrect: Boolean?,
    onWordRemove: (Int) -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val borderColor =
        when (isCorrect) {
            true -> MaterialTheme.successColor
            false -> colors.error
            null -> colors.outline
        }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        border = BorderStroke(1.dp, borderColor),
    ) {
        FlowRow(
            modifier = Modifier.fillMaxWidth().heightIn(min = 112.dp).padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            pickedWords.forEach { index ->
                Button(
                    onClick = { onWordRemove(index) },
                    enabled = isCorrect == null,
                    shape = MaterialTheme.shapes.small,
                ) {
                    Text(task.words[index])
                }
            }
        }
    }
}

/** Использованные слова остаются на месте, чтобы кнопки не прыгали. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordBank(
    words: List<String>,
    pickedWords: List<Int>,
    onWordPick: (Int) -> Unit,
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        words.forEachIndexed { index, word ->
            OutlinedButton(
                onClick = { onWordPick(index) },
                enabled = index !in pickedWords,
                shape = MaterialTheme.shapes.small,
            ) {
                Text(word)
            }
        }
    }
}

@Composable
private fun SentenceFeedback(
    task: SentenceTask,
    isCorrect: Boolean,
) {
    val correctSentence = task.answer.joinToString(" ")

    Text(
        text = if (isCorrect) "✓ Верно!" else "✕ Правильно: $correctSentence. Повторим чуть позже.",
        style = MaterialTheme.typography.titleMedium,
        color = if (isCorrect) MaterialTheme.successColor else MaterialTheme.colorScheme.error,
    )
}
