package com.swiggyclone.core.designsystem.spacing

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Figma "Spacing" collection (`space/0` … `space/48`) plus the 16 dp screen gutter. */
@Immutable
data class AppSpacing(
    val space0: Dp = 0.dp,
    val space4: Dp = 4.dp,
    val space8: Dp = 8.dp,
    val space12: Dp = 12.dp,
    val space16: Dp = 16.dp,
    val space24: Dp = 24.dp,
    val space32: Dp = 32.dp,
    val space48: Dp = 48.dp,
    /** Horizontal screen padding (Figma screens are 360 wide with 328 content). */
    val gutter: Dp = 16.dp,
) {
    /** Every step with its Figma name, for the catalog. */
    val all: List<Pair<String, Dp>>
        get() = listOf(
            "space/0" to space0, "space/4" to space4, "space/8" to space8, "space/12" to space12,
            "space/16" to space16, "space/24" to space24, "space/32" to space32, "space/48" to space48,
        )
}

/** Provided by `AppTheme`. */
val LocalAppSpacing = staticCompositionLocalOf { AppSpacing() }
