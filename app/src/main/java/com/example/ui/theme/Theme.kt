package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val StudyLightColorScheme = lightColorScheme(
    primary = BrightBlue,
    onPrimary = CrispWhite,
    primaryContainer = SkyTint,
    onPrimaryContainer = DeepSapphire,
    secondary = ElectricPurple,
    onSecondary = CrispWhite,
    secondaryContainer = SoftViolet,
    onSecondaryContainer = DeepPurple,
    tertiary = OrchidAccent,
    onTertiary = CrispWhite,
    background = SnowSurface,
    onBackground = SlateInk,
    surface = CrispWhite,
    onSurface = SlateInk,
    surfaceVariant = LavenderSurface,
    onSurfaceVariant = MutedSlate,
    outline = OutlineLavender,
    error = ErrorRose,
    onError = CrispWhite
)

private val StudyDarkColorScheme = darkColorScheme(
    primary = LightIndigo,
    onPrimary = DeepSapphire,
    primaryContainer = RoyalBlue,
    onPrimaryContainer = SkyTint,
    secondary = LightViolet,
    onSecondary = DeepPurple,
    secondaryContainer = DeepPurple,
    onSecondaryContainer = SoftViolet,
    tertiary = OrchidAccent,
    onTertiary = MidnightBg,
    background = MidnightBg,
    onBackground = IceBlueText,
    surface = MidnightSurface,
    onSurface = IceBlueText,
    surfaceVariant = MidnightCard,
    onSurfaceVariant = ColorTokens.DarkMutedText,
    outline = MidnightOutline,
    error = ErrorRose,
    onError = CrispWhite
)

private object ColorTokens {
    val DarkMutedText = androidx.compose.ui.graphics.Color(0xFF94A3B8)
}

val StudyShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun StudyXFunTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) StudyDarkColorScheme else StudyLightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = StudyTypography,
        shapes = StudyShapes,
        content = content
    )
}
