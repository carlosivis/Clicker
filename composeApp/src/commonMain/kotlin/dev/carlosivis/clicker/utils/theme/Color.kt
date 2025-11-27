package dev.carlosivis.clicker.utils.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Paleta de cores - Verde como base
val PrimaryGreen = Color(0xFF2E7D32)
val PrimaryGreenLight = Color(0xFF4CAF50)
val SecondaryGreen = Color(0xFF1B5E20)
val TertiaryGreen = Color(0xFF81C784)

val BackgroundLight = Color(0xFFFAFAFA)
val SurfaceLight = Color(0xFFFFFFFF)
val BackgroundDark = Color(0xFF0F1419)
val SurfaceDark = Color(0xFF1A1F26)
val ErrorColor = Color(0xFFB3261E)
val ErrorColorLight = Color(0xFFF9DEDC)

val LightColors = lightColorScheme(
    primary = PrimaryGreen,
    onPrimary = Color.White,
    primaryContainer = TertiaryGreen,
    onPrimaryContainer = Color.White,
    secondary = SecondaryGreen,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFC8E6C9),
    onSecondaryContainer = SecondaryGreen,
    tertiary = TertiaryGreen,
    onTertiary = Color.White,
    background = BackgroundLight,
    onBackground = Color(0xFF1A1A1A),
    surface = SurfaceLight,
    onSurface = Color(0xFF1A1A1A),
    error = ErrorColor,
    onError = Color.White,
    errorContainer = ErrorColorLight,
    onErrorContainer = ErrorColor
)

val DarkColors = darkColorScheme(
    primary = PrimaryGreenLight,
    onPrimary = Color.Black,
    primaryContainer = SecondaryGreen,
    onPrimaryContainer = TertiaryGreen,
    secondary = TertiaryGreen,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF2E7D32),
    onSecondaryContainer = Color.White,
    tertiary = PrimaryGreenLight,
    onTertiary = Color.Black,
    background = BackgroundDark,
    onBackground = Color(0xFFE1E1E1),
    surface = SurfaceDark,
    onSurface = Color(0xFFE1E1E1),
    error = Color(0xFFF2B8B5),
    onError = ErrorColor,
    errorContainer = Color(0xFF601E16),
    onErrorContainer = Color(0xFFF9DEDC)
)
