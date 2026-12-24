
package com.daglang.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.daglang.ui.screens.AboutScreen
import com.daglang.ui.screens.HomeRoute
import com.daglang.ui.screens.LessonRoute

private data object Home

private data object About

private data class LessonKey(
    val lessonId: Long,
)

@Composable
fun AppNavigation() {
    val backStack =
        remember {
            mutableStateListOf<Any>(Home)
        }

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryProvider = { key ->
            when (key) {
                Home ->
                    NavEntry(key) {
                        HomeRoute(
                            onLessonClick = { lessonId ->
                                backStack.add(LessonKey(lessonId))
                            },
                            onAboutClick = {
                                backStack.add(About)
                            },
                        )
                    }

                About ->
                    NavEntry(key) {
                        AboutScreen(
                            onBackClick = {
                                if (backStack.size > 1) {
                                    backStack.removeLastOrNull()
                                }
                            },
                        )
                    }

                is LessonKey ->
                    NavEntry(key) {
                        LessonRoute(
                            lessonId = key.lessonId,
                            onBackClick = {
                                if (backStack.size > 1) {
                                    backStack.removeLastOrNull()
                                }
                            },
                        )
                    }

                else -> error("Unknown navigation key: $key")
            }
        },
    )
}
