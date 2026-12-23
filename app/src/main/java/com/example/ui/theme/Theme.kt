package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AstroLightColorScheme = lightColorScheme(
    primary = RoyalAmethyst,
    onPrimary = Color.White,
    primaryContainer = SoftLavender,
    onPrimaryContainer = DeepRoyalPurple,
    secondary = AntiqueGold,
    onSecondary = DeepRoyalPurple,
    secondaryContainer = WarmGoldContainer,
    onSecondaryContainer = BronzeGold,
    tertiary = VibrantOrchid,
    onTertiary = Color.White,
    tertiaryContainer = MistLavender,
    onTertiaryContainer = ImperialViolet,
    background = CanvasTint,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = SoftLavender,
    onSurfaceVariant = TextSecondary,
    outline = OutlineSubtle,
    outlineVariant = Color(0xFFEEE8F5),
    error = CrimsonAlert,
    onError = Color.White,
    errorContainer = CrimsonContainer,
    onErrorContainer = CrimsonAlert,
)

@Composable
fun AstroConnectTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = AstroLightColorScheme,
        typography = AstroTypography,
        shapes = AstroShapes,
        content = content
    )
}
