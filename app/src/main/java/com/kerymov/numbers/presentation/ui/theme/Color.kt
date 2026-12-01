package com.kerymov.numbers.presentation.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val Light = Color(0xFFE9EFEC)
val Dark = Color(0xFF17132A)
val IndigoDeep = Color(0xFF140B38)
val IndigoMid = Color(0xFF281566)
val VioletGlow = Color(0xFF4B259E)
val CyanAccent = Color(0xFF38BDF8)
val MagentaAccent = Color(0xFFEC4899)
val CoralError = Color(0xFFFF6B6B)
val WarmGold = Color(0xFFFACC15)

val LightBackground = Color(0xFFF6F5FC)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFECE8F8)
val LightOnSurface = Color(0xFF17132A)
val LightOnSurfaceVariant = Color(0xFF565073)

val DarkBackground = Color(0xFF0C071D)
val DarkSurface = Color(0xFF17102E)
val DarkSurfaceVariant = Color(0xFF241947)
val DarkOnSurface = Color(0xFFF3F0FF)
val DarkOnSurfaceVariant = Color(0xFFB7B0D6)

data class HeaderGradientColors(
    val brush: Brush,
    val contentColor: Color,
    val subtitleColor: Color
)

val LightHeaderGradient = HeaderGradientColors(
    brush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1B0E47),
            Color(0xFF351B7A),
            Color(0xFF5328A8)
        )
    ),
    contentColor = Color.White,
    subtitleColor = Color.White.copy(alpha = 0.82f)
)

val DarkHeaderGradient = HeaderGradientColors(
    brush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF090517),
            Color(0xFF1E104A),
            Color(0xFF331975)
        )
    ),
    contentColor = Color.White,
    subtitleColor = Color(0xFFD6CCFF)
)