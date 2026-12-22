package com.swiggyclone.core.designsystem.color

import androidx.compose.ui.graphics.Color

/**
 * Static facade over the **light** semantic colours, for code that cannot read a CompositionLocal
 * (XML-free Android APIs, notifications). In Compose always prefer `AppTheme.colors`, which follows
 * dark mode.
 */
object AppColors {
    /** `brand/primary` — Swiggy orange. */
    val Brand: Color = LightAppColors.brandPrimary
    /** `brand/pressed`. */
    val BrandPressed: Color = LightAppColors.brandPressed
    /** `text/primary`. */
    val TextPrimary: Color = LightAppColors.textPrimary
    /** `text/secondary`. */
    val TextSecondary: Color = LightAppColors.textSecondary
    /** `bg/default`. */
    val Background: Color = LightAppColors.bgDefault
    /** `border/default`. */
    val Border: Color = LightAppColors.borderDefault
    /** `status/success`. */
    val Success: Color = LightAppColors.statusSuccess
    /** `status/error`. */
    val Error: Color = LightAppColors.statusError
    /** `food/veg`. */
    val Veg: Color = LightAppColors.foodVeg
    /** `food/nonveg`. */
    val NonVeg: Color = LightAppColors.foodNonveg
    /** `header/bg`. */
    val Header: Color = LightAppColors.headerBg
    val White: Color = AppPalette.White
    val Black: Color = AppPalette.Black
}
