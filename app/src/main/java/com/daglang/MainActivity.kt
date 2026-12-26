package com.daglang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.daglang.navigation.AppNavigation
import com.daglang.ui.theme.DagLangTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Значки системных панелей подстраиваются под светлую и тёмную тему.
        enableEdgeToEdge()

        setContent {
            DagLangTheme {
                AppNavigation()
            }
        }
    }
}
