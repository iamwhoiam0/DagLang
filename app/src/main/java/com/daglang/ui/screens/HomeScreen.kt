package com.daglang.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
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
    val screenModifier =
        Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(horizontal = 20.dp)

    if (uiState is CourseMapUiState.Success) {
        CourseMapContent(
            state = uiState,
            onLessonClick = onLessonClick,
            onReviewClick = onReviewClick,
            onAboutClick = onAboutClick,
            modifier = screenModifier,
        )
    } else {
        Column(
            modifier = screenModifier.verticalScroll(rememberScrollState()).padding(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            HomeHeader()
            HomePlaceholder(uiState = uiState, onRetryClick = onRetryClick)
            TextButton(onClick = onAboutClick) {
                Text("О приложении")
            }
        }
    }
}

@Composable
private fun HomePlaceholder(
    uiState: CourseMapUiState,
    onRetryClick: () -> Unit,
) {
    when (uiState) {
        CourseMapUiState.Loading -> CircularProgressIndicator()

        CourseMapUiState.Empty -> EmptyCourseContent(modifier = Modifier.fillMaxWidth())

        is CourseMapUiState.Error ->
            ErrorContent(
                message = uiState.message,
                onRetryClick = onRetryClick,
                modifier = Modifier.fillMaxWidth(),
            )

        is CourseMapUiState.Success -> Unit
    }
}

@Composable
private fun HomeHeader() {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = "DAG LANG",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = "Ваш путь к языку",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text = "Небольшой шаг сегодня — большая уверенность завтра.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun EmptyCourseContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Ваше обучение скоро начнётся",
            style = MaterialTheme.typography.titleLarge,
        )
        Text(
            text = "Когда курс будет доступен, он появится здесь.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun StudyStatsHeader(stats: StudyStats) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors =
            CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondary,
            ),
        shape = MaterialTheme.shapes.large,
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StatsValue(
                value = "${stats.streakDays}",
                label = "ДНЕЙ ПОДРЯД",
            )
            Spacer(modifier = Modifier.width(12.dp))
            StatsValue(
                value = "${stats.totalXp} XP",
                label = "ОПЫТ",
            )
            Spacer(modifier = Modifier.width(12.dp))
            StatsValue(
                value = "${stats.totalDays}",
                label = "ДНЕЙ УЧЁБЫ",
            )
        }
    }
}

@Composable
private fun StatsValue(
    value: String,
    label: String,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSecondary,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.75f),
        )
    }
}

@Composable
private fun CourseMapContent(
    state: CourseMapUiState.Success,
    onLessonClick: (Long) -> Unit,
    onReviewClick: () -> Unit,
    onAboutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val courseMap = state.courseMap

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { HomeHeader() }

        item { StudyStatsHeader(stats = state.stats) }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "ПРОГРАММА ОБУЧЕНИЯ",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = courseMap.course.name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
        }

        courseMap.units.forEach { unitWithLessons ->
            item(key = "unit-${unitWithLessons.unit.id}") {
                Text(
                    text = unitWithLessons.unit.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 8.dp, bottom = 2.dp),
                )
            }

            items(
                items = unitWithLessons.lessons,
                key = { "lesson-${it.id}" },
            ) { lesson ->
                LessonCard(
                    lesson = lesson,
                    isCompleted = lesson.id in state.completedLessonIds,
                    onClick = { onLessonClick(lesson.id) },
                )
            }
        }

        item {
            HomeActions(
                reviewCount = state.reviewCount,
                onReviewClick = onReviewClick,
                onAboutClick = onAboutClick,
            )
        }
    }
}

@Composable
private fun HomeActions(
    reviewCount: Int,
    onReviewClick: () -> Unit,
    onAboutClick: () -> Unit,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        if (reviewCount > 0) {
            OutlinedButton(
                onClick = onReviewClick,
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(vertical = 14.dp),
            ) {
                Text("Повторить ошибки · $reviewCount")
            }
        }

        TextButton(onClick = onAboutClick) {
            Text("О приложении")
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
        shape = MaterialTheme.shapes.medium,
        colors =
            CardDefaults.cardColors(
                containerColor =
                    if (isCompleted) {
                        MaterialTheme.colorScheme.surfaceVariant
                    } else {
                        MaterialTheme.colorScheme.surface
                    },
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                modifier = Modifier.size(42.dp),
                shape = CircleShape,
                color =
                    if (isCompleted) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.primaryContainer
                    },
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = if (isCompleted) "✓" else "→",
                        style = MaterialTheme.typography.titleMedium,
                        color =
                            if (isCompleted) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            },
                        fontWeight = FontWeight.Bold,
                    )
                }
            }

            Column(
                modifier =
                    Modifier
                        .weight(1f)
                        .padding(start = 14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = lesson.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = "${lesson.estimatedDurationMinutes} мин",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            if (isCompleted) {
                Text(
                    text = "Пройден",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
    }
}
