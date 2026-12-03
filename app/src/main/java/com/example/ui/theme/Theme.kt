package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class ContabSemanticPalette(
    val masteryBg: Color,
    val masteryText: Color,
    val masteryBorder: Color,
    val reviewBg: Color,
    val reviewText: Color,
    val reviewBorder: Color,
    val errorBg: Color,
    val errorText: Color,
    val errorBorder: Color
)

private val LightSemanticPalette = ContabSemanticPalette(
    masteryBg = MasteryGreenSoft,
    masteryText = OnEmeraldContainer,
    masteryBorder = MasteryGreen,
    reviewBg = ReviewAmberSoft,
    reviewText = OnAmberContainer,
    reviewBorder = ReviewAmber,
    errorBg = ErrorCrimsonSoft,
    errorText = Color(0xFF991B1B),
    errorBorder = ErrorCrimson
)

private val DarkSemanticPalette = ContabSemanticPalette(
    masteryBg = MasteryGreenDarkBg,
    masteryText = MasteryGreenDarkInk,
    masteryBorder = DarkEmeraldPrimary,
    reviewBg = ReviewAmberDarkBg,
    reviewText = ReviewAmberDarkInk,
    reviewBorder = DarkAmberTertiary,
    errorBg = ErrorCrimsonDarkBg,
    errorText = ErrorCrimsonDarkInk,
    errorBorder = Color(0xFFF87171)
)

val LocalContabSemanticPalette = staticCompositionLocalOf { LightSemanticPalette }

object ContabTheme {
    val semantic: ContabSemanticPalette
        @Composable get() = LocalContabSemanticPalette.current
}

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = OnEmeraldContainer,
    secondary = IndigoSecondary,
    onSecondary = Color.White,
    secondaryContainer = IndigoContainer,
    onSecondaryContainer = OnIndigoContainer,
    tertiary = AmberTertiary,
    onTertiary = Color.White,
    tertiaryContainer = AmberContainer,
    onTertiaryContainer = OnAmberContainer,
    background = SlatePaperBackground,
    onBackground = SlateInkText,
    surface = PureWhiteSurface,
    onSurface = SlateInkText,
    surfaceVariant = SlateSurfaceSoft,
    onSurfaceVariant = SlateMutedText,
    surfaceContainerLow = SlateSurfaceSoft,
    surfaceContainer = SlateSurfaceSoft,
    surfaceContainerHigh = SlateSurfaceHigh,
    outline = SlateOutline,
    outlineVariant = SlateSurfaceHigh,
    error = ErrorCrimson,
    onError = Color.White,
    errorContainer = ErrorCrimsonSoft,
    onErrorContainer = Color(0xFF7F1D1D)
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkEmeraldPrimary,
    onPrimary = DarkOnEmerald,
    primaryContainer = DarkEmeraldContainer,
    onPrimaryContainer = EmeraldContainer,
    secondary = DarkIndigoSecondary,
    onSecondary = Color(0xFF1E1B4B),
    secondaryContainer = DarkIndigoContainer,
    onSecondaryContainer = IndigoContainer,
    tertiary = DarkAmberTertiary,
    onTertiary = Color(0xFF451A03),
    tertiaryContainer = DarkAmberContainer,
    onTertiaryContainer = AmberContainer,
    background = DarkSlateBackground,
    onBackground = DarkSlateInk,
    surface = DarkSlateSurface,
    onSurface = DarkSlateInk,
    surfaceVariant = DarkSlateSurfaceHigh,
    onSurfaceVariant = DarkSlateMuted,
    surfaceContainerLow = DarkSlateSurface,
    surfaceContainer = DarkSlateSurface,
    surfaceContainerHigh = DarkSlateSurfaceHigh,
    outline = DarkSlateBorder,
    outlineVariant = DarkSlateBorder,
    error = Color(0xFFFCA5A5),
    onError = Color(0xFF7F1D1D),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = ErrorCrimsonSoft
)

val ContabShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun ContabCardsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val semanticPalette = if (darkTheme) DarkSemanticPalette else LightSemanticPalette

    CompositionLocalProvider(LocalContabSemanticPalette provides semanticPalette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ContabTypography,
            shapes = ContabShapes,
            content = content
        )
    }
}
