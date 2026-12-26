package com.daglang.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daglang.core.model.exercise.NewWord
import com.daglang.core.model.learningitem.Example

@Composable
fun NewWordContent(
    newWord: NewWord,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        SectionLabel("НОВОЕ СЛОВО")
        WordCard(newWord = newWord)
        newWord.example?.let { ExampleCard(example = it) }
    }
}

@Composable
private fun WordCard(newWord: NewWord) {
    val colors = MaterialTheme.colorScheme

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = colors.secondary),
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = newWord.word,
                style = MaterialTheme.typography.headlineLarge,
                color = colors.onSecondary,
            )
            Text(
                text = newWord.translation,
                style = MaterialTheme.typography.titleLarge,
                color = colors.onSecondary,
            )
        }
    }
}

@Composable
private fun ExampleCard(example: Example) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            SectionLabel("ПРИМЕР")
            Text(
                text = example.sourceText,
                style = MaterialTheme.typography.titleLarge,
            )
            Text(
                text = example.translation,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
