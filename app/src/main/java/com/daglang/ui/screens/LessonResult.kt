package com.daglang.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LessonResult(
    mistakeCount: Int,
    earnedXp: Int?,
    isReview: Boolean,
    onDoneClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Column(
            modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            DoneBadge()
            Text(
                text = if (isReview) "Повторение завершено" else "Урок пройден",
                style = MaterialTheme.typography.headlineMedium,
            )
            ResultStats(mistakeCount = mistakeCount, earnedXp = earnedXp)
            if (earnedXp == null) {
                Text(
                    text = "Не удалось сохранить прогресс",
                    color = MaterialTheme.colorScheme.error,
                )
            }
        }

        Button(
            onClick = onDoneClick,
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
        ) {
            Text("К курсу")
        }
    }
}

@Composable
private fun DoneBadge() {
    Surface(
        modifier = Modifier.padding(top = 40.dp).size(96.dp),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.primary,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text = "✓", style = MaterialTheme.typography.displayLarge)
        }
    }
}

@Composable
private fun ResultStats(
    mistakeCount: Int,
    earnedXp: Int?,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        ResultCard(value = "$mistakeCount", label = "ОШИБОК", modifier = Modifier.weight(1f))
        earnedXp?.let { ResultCard(value = "+$it", label = "XP", modifier = Modifier.weight(1f)) }
    }
}

@Composable
private fun ResultCard(
    value: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(text = value, style = MaterialTheme.typography.headlineMedium)
            SectionLabel(label)
        }
    }
}
