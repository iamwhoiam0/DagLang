package com.daglang.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.daglang.ui.screens.AboutScreen
import com.daglang.ui.screens.HomeRoute
import com.daglang.ui.screens.LessonRoute

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Home)
    val currentKey = backStack.lastOrNull()
    val selectedDestination = when (currentKey) {
        Review -> MainDestination.REVIEW
        Home -> MainDestination.LEARN
        else -> null
    }

    val navigateBack: () -> Unit = {
        if (backStack.size > 1) {
            backStack.removeLastOrNull()
        }
    }

    val navigateToDestination: (MainDestination) -> Unit = { destination ->
        val key = when (destination) {
            MainDestination.LEARN -> Home
            MainDestination.REVIEW -> Review
        }
        if (backStack.lastOrNull() != key) {
            backStack.clear()
            backStack.add(key)
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (selectedDestination != null) {
                MainNavigationBar(
                    selectedDestination = selectedDestination,
                    onDestinationSelected = navigateToDestination,
                )
            }
        },
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier.padding(innerPadding),
            backStack = backStack,
            onBack = navigateBack,
            entryDecorators =
                listOf(
                    // Сохраняет UI-состояние экрана (например, позицию списка).
                    rememberSaveableStateHolderNavEntryDecorator(),
                    // Даёт каждому экрану в стеке свои ViewModel и очищает их после закрытия.
                    rememberViewModelStoreNavEntryDecorator(),
                ),
            entryProvider = { key ->
                when (key) {
                    Home ->
                        NavEntry(key) {
                            HomeRoute(
                                onLessonClick = { lessonId -> backStack.add(LessonKey(lessonId)) },
                                onReviewClick = { backStack.add(Review) },
                                onAboutClick = { backStack.add(About) },
                            )
                        }

                    About ->
                        NavEntry(key) {
                            AboutScreen(onBackClick = navigateBack)
                        }

                    is LessonKey ->
                        NavEntry(key) {
                            LessonRoute(lessonId = key.lessonId, onBackClick = navigateBack)
                        }

                    Review ->
                        NavEntry(key) {
                            LessonRoute(lessonId = null, onBackClick = navigateBack)
                        }

                    else -> error("Unknown navigation key: $key")
                }
            },
        )
    }
}
