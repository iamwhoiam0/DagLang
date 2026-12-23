
package com.daglang.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.daglang.ui.screens.AboutScreen
import com.daglang.ui.screens.HomeRoute

private data object Home

private data object About

@Composable
fun AppNavigation() {
    val backStack = remember {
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
                Home -> NavEntry(key) {
                    HomeRoute(
                        onAboutClick = {
                            backStack.add(About)
                        },
                    )
                }

                About -> NavEntry(key) {
                    AboutScreen(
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