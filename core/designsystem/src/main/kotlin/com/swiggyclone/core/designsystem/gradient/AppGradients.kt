package com.swiggyclone.core.designsystem.gradient

import androidx.compose.foundation.background
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import com.swiggyclone.core.designsystem.color.AppPalette
import com.swiggyclone.core.designsystem.color.GradientColors

/** Gradients used in the Figma screens (no gradient paint styles exist, these are read off the nodes). */
object AppGradients {
    /** Home header "Food panel": night/600 → night/800, top to bottom. */
    val header: Brush = Brush.verticalGradient(listOf(AppPalette.Night.c600, AppPalette.Night.c800))
    /** Image placeholder used by every card `Image` rectangle. */
    val imagePlaceholder: Brush = Brush.verticalGradient(listOf(GradientColors.ImageStart, GradientColors.ImageEnd))
    /** Restaurant card media scrim (bottom 90 dp): transparent → black 75 %. */
    val cardScrim: Brush = Brush.verticalGradient(listOf(GradientColors.ScrimClear, GradientColors.ScrimCard))
    /** Restaurant tile media scrim: transparent → black 80 %. */
    val tileScrim: Brush = Brush.verticalGradient(listOf(GradientColors.ScrimClear, GradientColors.ScrimTile))
    /** Dineout deal tile. */
    val dineoutDeal: Brush = Brush.verticalGradient(listOf(GradientColors.DealStart, GradientColors.DealEnd))

    val all: List<Pair<String, Brush>> = listOf(
        "header" to header, "imagePlaceholder" to imagePlaceholder, "cardScrim" to cardScrim,
        "tileScrim" to tileScrim, "dineoutDeal" to dineoutDeal,
    )
}

/** Paints the purple home header gradient. */
fun Modifier.headerBackground(shape: Shape = RectangleShape): Modifier = background(AppGradients.header, shape)
