package com.daglang.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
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
    val selectedDestination =
        when (currentKey) {
            Review -> MainDestination.REVIEW
            Home -> MainDestination.LEARN
            else -> null
        }

    val navigateBack: () -> Unit = {
        if (backStack.size > 1) {
            backStack.removeLastOrNull()
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (selectedDestination != null) {
                MainNavigationBar(
                    selectedDestination = selectedDestination,
                    onDestinationSelected = backStack::openDestination,
                )
            }
        },
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier.padding(innerPadding).consumeWindowInsets(innerPadding),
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
                                onLessonClick = { lessonId -> backStack.pushSingle(LessonKey(lessonId)) },
                                onReviewClick = { backStack.pushSingle(Review) },
                                onAboutClick = { backStack.pushSingle(About) },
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

/** Защита от двойного нажатия: один и тот же экран не добавляется дважды подряд. */
private fun NavBackStack<NavKey>.pushSingle(key: NavKey) {
    if (lastOrNull() != key) {
        add(key)
    }
}

/** Home всегда остаётся в основании стека, чтобы «Назад» из любой вкладки вело на него. */
private fun NavBackStack<NavKey>.openDestination(destination: MainDestination) {
    when (destination) {
        MainDestination.LEARN -> while (size > 1) removeLastOrNull()
        MainDestination.REVIEW -> pushSingle(Review)
    }
}
