package com.kerymov.numbers.presentation.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val LightColorScheme = lightColorScheme(
    primary = VioletGlow,
    onPrimary = Light,
    primaryContainer = LightSurfaceVariant,
    onPrimaryContainer = IndigoDeep,
    secondary = CyanAccent,
    onSecondary = IndigoDeep,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    error = CoralError,
    onError = Dark,
    outline = VioletGlow.copy(alpha = 0.35f)
)

val DarkColorScheme = darkColorScheme(
    primary = CyanAccent,
    onPrimary = IndigoDeep,
    primaryContainer = IndigoMid,
    onPrimaryContainer = DarkOnSurface,
    secondary = MagentaAccent,
    onSecondary = Light,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    error = CoralError,
    onError = Dark,
    outline = CyanAccent.copy(alpha = 0.45f)
)

val LocalHeaderGradient = staticCompositionLocalOf { LightHeaderGradient }

@Composable
fun NumbersTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val headerGradient = if (darkTheme) DarkHeaderGradient else LightHeaderGradient

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val controller = WindowCompat.getInsetsController(window, view)

            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    CompositionLocalProvider(LocalHeaderGradient provides headerGradient) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}