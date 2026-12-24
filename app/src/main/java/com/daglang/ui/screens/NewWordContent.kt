package com.daglang.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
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
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Новое слово")

        Text(
            text = newWord.word,
            style = MaterialTheme.typography.headlineLarge,
        )

        Text(
            text = newWord.translation,
            style = MaterialTheme.typography.titleLarge,
        )

        newWord.example?.let { ExampleCard(example = it) }
    }
}

@Composable
private fun ExampleCard(example: Example) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = example.sourceText,
                style = MaterialTheme.typography.titleMedium,
            )

            Text(
                text = example.translation,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}
