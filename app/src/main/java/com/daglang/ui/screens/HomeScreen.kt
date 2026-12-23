
package com.daglang.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daglang.core.model.learningitem.LearningItem
import com.daglang.ui.state.LearningItemUiState

@Composable
fun HomeScreen(
    uiState: LearningItemUiState,
    onAboutClick: () -> Unit,
    onRetryClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        when (uiState) {
            LearningItemUiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.padding(16.dp),
                )
            }

            is LearningItemUiState.Success -> {
                if (uiState.items.isEmpty()) {
                    EmptyLearningItems(
                        modifier = Modifier.weight(1f),
                    )
                } else {
                    LearningItemsList(
                        items = uiState.items,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            is LearningItemUiState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = uiState.message,
                        color = MaterialTheme.colorScheme.error,
                    )

                    Button(onClick = onRetryClick) {
                        Text("Повторить")
                    }
                }
            }
        }

        Button(
            onClick = onAboutClick,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("О приложении")
        }
    }
}

@Composable
private fun EmptyLearningItems(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = "Пока здесь нет учебных материалов",
            style = MaterialTheme.typography.titleMedium,
        )

        Text(
            text = "Учебные элементы появятся здесь после добавления.",
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Composable
private fun LearningItemsList(
    items: List<LearningItem>,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item {
            Text(
                text = "Учебные элементы: ${items.size}",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 8.dp),
            )
        }

        items(
            items = items,
            key = { it.id },
        ) { learningItem ->
            LearningItemCard(learningItem)
        }
    }
}

@Composable
private fun LearningItemCard(
    learningItem: LearningItem,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = learningItem.sourceText,
                style = MaterialTheme.typography.titleMedium,
            )

            Text(
                text = learningItem.translation,
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}
