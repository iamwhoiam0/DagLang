package com.daglang.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daglang.core.model.CourseMap
import com.daglang.core.model.Lesson
import com.daglang.core.model.progress.StudyStats
import com.daglang.ui.components.ErrorContent
import com.daglang.ui.state.CourseMapUiState

@Composable
fun HomeScreen(
    uiState: CourseMapUiState,
    onLessonClick: (Long) -> Unit,
    onReviewClick: () -> Unit,
    onAboutClick: () -> Unit,
    onRetryClick: () -> Unit,
) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val contentModifier = Modifier.fillMaxWidth().weight(1f)

        if (uiState is CourseMapUiState.Success) {
            StudyStatsHeader(stats = uiState.stats)
        }

        when (uiState) {
            CourseMapUiState.Loading -> CircularProgressIndicator()

            CourseMapUiState.Empty -> Text("Пока нет доступных курсов", modifier = contentModifier)

            is CourseMapUiState.Success ->
                CourseMapContent(
                    courseMap = uiState.courseMap,
                    completedLessonIds = uiState.completedLessonIds,
                    onLessonClick = onLessonClick,
                    modifier = contentModifier,
                )

            is CourseMapUiState.Error ->
                ErrorContent(
                    message = uiState.message,
                    onRetryClick = onRetryClick,
                    modifier = contentModifier,
                )
        }

        if (uiState is CourseMapUiState.Success && uiState.reviewCount > 0) {
            OutlinedButton(
                onClick = onReviewClick,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Повторить ошибки (${uiState.reviewCount})")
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
private fun StudyStatsHeader(stats: StudyStats) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Серия: ${stats.streakDays} дн. · ${stats.totalXp} XP",
            style = MaterialTheme.typography.titleMedium,
        )

        Text(
            text = "Всего дней занятий: ${stats.totalDays}",
            style = MaterialTheme.typography.bodySmall,
        )
    }
}

@Composable
private fun CourseMapContent(
    courseMap: CourseMap,
    completedLessonIds: Set<Long>,
    onLessonClick: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item {
            Text(
                text = courseMap.course.name,
                style = MaterialTheme.typography.headlineSmall,
            )
        }

        courseMap.units.forEach { unitWithLessons ->
            item(key = "unit-${unitWithLessons.unit.id}") {
                Text(
                    text = unitWithLessons.unit.name,
                    style = MaterialTheme.typography.titleLarge,
                )
            }

            items(
                items = unitWithLessons.lessons,
                key = { "lesson-${it.id}" },
            ) { lesson ->
                LessonCard(
                    lesson = lesson,
                    isCompleted = lesson.id in completedLessonIds,
                    onClick = { onLessonClick(lesson.id) },
                )
            }
        }
    }
}

@Composable
private fun LessonCard(
    lesson: Lesson,
    isCompleted: Boolean,
    onClick: () -> Unit,
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = lesson.name,
                style = MaterialTheme.typography.titleMedium,
            )

            Text(
                text = "${lesson.estimatedDurationMinutes} мин",
                style = MaterialTheme.typography.bodyMedium,
            )

            if (isCompleted) {
                Text(
                    text = "✓ Пройден",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}
