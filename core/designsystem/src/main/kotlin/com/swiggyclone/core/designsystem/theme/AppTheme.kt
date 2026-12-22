package com.swiggyclone.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import com.swiggyclone.core.designsystem.color.AppColorScheme
import com.swiggyclone.core.designsystem.color.DarkAppColors
import com.swiggyclone.core.designsystem.color.DarkColors
import com.swiggyclone.core.designsystem.color.LightAppColors
import com.swiggyclone.core.designsystem.color.LightColors
import com.swiggyclone.core.designsystem.color.LocalAppColors
import com.swiggyclone.core.designsystem.shapes.AppShapes
import com.swiggyclone.core.designsystem.spacing.AppSpacing
import com.swiggyclone.core.designsystem.spacing.LocalAppSpacing
import com.swiggyclone.core.designsystem.typography.AppTextStyles
import com.swiggyclone.core.designsystem.typography.AppTypography
import com.swiggyclone.core.designsystem.typography.LocalAppTypography

/**
 * Root theme. Provides [AppTheme.colors] (Figma Color collection, Light or Dark mode),
 * [AppTheme.typography] and [AppTheme.spacing], plus the matching Material 3 theme.
 */
@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalAppSpacing provides AppSpacing(),
        LocalAppColors provides if (darkTheme) DarkAppColors else LightAppColors,
        LocalAppTypography provides AppTextStyles,
    ) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColors else LightColors,
            typography = AppTypography,
            shapes = AppShapes,
            content = content,
        )
    }
}

/** Accessors for the current theme values. */
object AppTheme {
    val colors: AppColorScheme
        @Composable @ReadOnlyComposable get() = LocalAppColors.current

    val typography: AppTextStyles
        @Composable @ReadOnlyComposable get() = LocalAppTypography.current

    val spacing: AppSpacing
        @Composable @ReadOnlyComposable get() = LocalAppSpacing.current
}
