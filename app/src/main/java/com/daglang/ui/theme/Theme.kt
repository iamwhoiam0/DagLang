package com.daglang.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme =
    lightColorScheme(
        primary = DagLangTerracotta,
        onPrimary = Color.White,
        primaryContainer = Color(0xFFF1DED5),
        onPrimaryContainer = Color(0xFF542719),
        secondary = DagLangInk,
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFE5E9F0),
        onSecondaryContainer = DagLangInk,
        tertiary = DagLangSaffron,
        onTertiary = DagLangInk,
        background = DagLangBackground,
        onBackground = DagLangInk,
        surface = DagLangSurface,
        onSurface = DagLangInk,
        surfaceVariant = DagLangSurfaceVariant,
        onSurfaceVariant = DagLangTextSecondary,
        outline = DagLangOutline,
        outlineVariant = Color(0xFFE8E1D7),
        error = DagLangError,
        onError = Color.White,
        errorContainer = Color(0xFFF8E2DE),
        onErrorContainer = Color(0xFF5F211C),
    )

private val DarkColorScheme =
    darkColorScheme(
        primary = Color(0xFFE3A18A),
        onPrimary = Color(0xFF542719),
        primaryContainer = Color(0xFF783B29),
        onPrimaryContainer = Color(0xFFFFDBCE),
        secondary = Color(0xFFBEC8DE),
        onSecondary = Color(0xFF26334F),
        secondaryContainer = Color(0xFF3A4967),
        onSecondaryContainer = Color(0xFFDCE3F3),
        tertiary = Color(0xFFE8BD69),
        onTertiary = Color(0xFF3D2D0B),
        background = Color(0xFF171D2B),
        onBackground = Color(0xFFE9E3DA),
        surface = Color(0xFF202838),
        onSurface = Color(0xFFE9E3DA),
        surfaceVariant = Color(0xFF343D4D),
        onSurfaceVariant = Color(0xFFC5BDB2),
        outline = Color(0xFF777D88),
        outlineVariant = Color(0xFF454E5E),
        error = Color(0xFFFFB4A9),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD4),
    )

private val DagLangShapes =
    Shapes(
        small = RoundedCornerShape(12.dp),
        medium = RoundedCornerShape(16.dp),
        large = RoundedCornerShape(20.dp),
        extraLarge = RoundedCornerShape(24.dp),
    )

@Composable
fun DagLangTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        shapes = DagLangShapes,
        content = content,
    )
}
