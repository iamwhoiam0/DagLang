package com.daglang.navigation

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

internal enum class MainDestination {
    LEARN,
    REVIEW,
}

@Composable
internal fun MainNavigationBar(
    selectedDestination: MainDestination,
    onDestinationSelected: (MainDestination) -> Unit,
) {
    NavigationBar {
        NavigationBarItem(
            selected = selectedDestination == MainDestination.LEARN,
            onClick = { onDestinationSelected(MainDestination.LEARN) },
            icon = { Text("⌂") },
            label = { Text("Учиться") },
        )
        NavigationBarItem(
            selected = selectedDestination == MainDestination.REVIEW,
            onClick = { onDestinationSelected(MainDestination.REVIEW) },
            icon = { Text("↻") },
            label = { Text("Повторение") },
        )
    }
}
