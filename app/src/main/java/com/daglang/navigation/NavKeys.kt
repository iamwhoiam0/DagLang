package com.daglang.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

// Serializable нужен, чтобы стек экранов сохранялся при повороте и пересоздании процесса.

@Serializable
data object Home : NavKey

@Serializable
data object About : NavKey

@Serializable
data object Review : NavKey

@Serializable
data class LessonKey(
    val lessonId: Long,
) : NavKey
