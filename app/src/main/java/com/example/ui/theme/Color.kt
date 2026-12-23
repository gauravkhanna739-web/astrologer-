package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// AstroConnect Brand Palette: Royal Cosmic Purple + Antique Gold + Clean Light Content Surfaces
val CosmicMidnight = Color(0xFF140729)
val DeepRoyalPurple = Color(0xFF1E0B3B)
val ImperialViolet = Color(0xFF3A1A6E)
val RoyalAmethyst = Color(0xFF5B2D9E)
val VibrantOrchid = Color(0xFF7B4AC9)
val SoftLavender = Color(0xFFF3EEFA)
val MistLavender = Color(0xFFEDE6F7)
val SurfaceWhite = Color(0xFFFFFFFF)
val CanvasTint = Color(0xFFF8F6FC)

val AntiqueGold = Color(0xFFD9A426)
val RadiantGold = Color(0xFFEAB949)
val PaleGold = Color(0xFFFDF3D6)
val WarmGoldContainer = Color(0xFFFCF0CE)
val BronzeGold = Color(0xFF9E6E0B)

val EmeraldOnline = Color(0xFF15A362)
val EmeraldContainer = Color(0xFFE5F7EE)
val AmberBusy = Color(0xFFE08B1A)
val AmberContainer = Color(0xFFFFF3E0)
val CrimsonAlert = Color(0xFFD63B4E)
val CrimsonContainer = Color(0xFFFDECEF)
val SapphireInfo = Color(0xFF2B6CB0)
val SapphireContainer = Color(0xFFE8F1FB)

val TextPrimary = Color(0xFF1C1329)
val TextSecondary = Color(0xFF5D5270)
val TextTertiary = Color(0xFF8B80A0)
val OutlineSubtle = Color(0xFFE6DFEF)

// Reusable Brand Gradients
val CosmicGradient = Brush.verticalGradient(
    colors = listOf(CosmicMidnight, DeepRoyalPurple, ImperialViolet)
)

val HeroPurpleGradient = Brush.linearGradient(
    colors = listOf(Color(0xFF210C42), Color(0xFF472082), Color(0xFF6332A8))
)

val GoldGradient = Brush.linearGradient(
    colors = listOf(Color(0xFFD79E1E), Color(0xFFF2C85B), Color(0xFFE4AE2F))
)

val CardAuraGradient = Brush.linearGradient(
    colors = listOf(Color(0xFF33155E), Color(0xFF51248E))
)
