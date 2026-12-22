package com.swiggyclone.core.designsystem.color

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.lightColorScheme

/** Builds the Material 3 scheme from a semantic [AppColorScheme] so stock M3 widgets match the tokens. */
internal fun AppColorScheme.toMaterial(base: ColorScheme): ColorScheme = base.copy(
    primary = brandPrimary,
    onPrimary = textOnDark,
    primaryContainer = brandSubtle,
    onPrimaryContainer = textBrand,
    secondary = foodAdd,
    onSecondary = textOnDark,
    background = bgDefault,
    onBackground = textPrimary,
    surface = bgSurface,
    onSurface = textPrimary,
    surfaceVariant = bgSubtle,
    onSurfaceVariant = textSecondary,
    surfaceContainerLow = bgRaised,
    surfaceContainer = bgRaised,
    surfaceContainerHigh = bgRaised,
    inverseSurface = bgInverse,
    inverseOnSurface = textInverse,
    outline = borderStrong,
    outlineVariant = borderDefault,
    error = statusError,
    onError = textOnDark,
    errorContainer = statusErrorSubtle,
    scrim = AppPalette.Black,
)

/** Material 3 light scheme (Figma Color · Light). */
val LightColors: ColorScheme = LightAppColors.toMaterial(lightColorScheme())
