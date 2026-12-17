package com.astra.android.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AstraDarkColorScheme = darkColorScheme(
    primary = PrimaryViolet,
    onPrimary = Color.White,
    primaryContainer = PrimaryViolet.copy(alpha = 0.18f),
    onPrimaryContainer = PrimaryViolet,
    secondary = PrimaryBlue,
    onSecondary = Color.White,
    secondaryContainer = PrimaryBlue.copy(alpha = 0.16f),
    onSecondaryContainer = PrimaryBlue,
    tertiary = AccentTeal,
    background = DeepBackground,
    onBackground = TextPrimary,
    surface = SurfaceDark,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = TextSecondary,
    outline = StrokeSubtle,
    outlineVariant = StrokeSubtle,
    error = AccentRed,
    onError = Color.White,
    errorContainer = AccentRed.copy(alpha = 0.16f),
    onErrorContainer = AccentRed,
    surfaceTint = Color.Transparent
)

/**
 * Astra's premium dark theme. The app is intentionally dark-only.
 */
@Composable
fun AstraTheme(content: @Composable () -> Unit) {
    // Force dark regardless of system setting for a consistent premium look.
    MaterialTheme(
        colorScheme = AstraDarkColorScheme,
        typography = AstraTypography,
        content = content
    )
}
