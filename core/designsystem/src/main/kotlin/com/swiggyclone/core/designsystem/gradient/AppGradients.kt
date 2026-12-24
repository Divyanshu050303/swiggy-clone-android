package com.swiggyclone.core.designsystem.gradient

import androidx.compose.foundation.background
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import com.swiggyclone.core.designsystem.color.AppPalette
import com.swiggyclone.core.designsystem.color.GradientColors

object AppGradients {

    val header: Brush = Brush.verticalGradient(listOf(AppPalette.Night.c600, AppPalette.Night.c800))

    val imagePlaceholder: Brush = Brush.verticalGradient(listOf(GradientColors.ImageStart, GradientColors.ImageEnd))

    val cardScrim: Brush = Brush.verticalGradient(listOf(GradientColors.ScrimClear, GradientColors.ScrimCard))

    val tileScrim: Brush = Brush.verticalGradient(listOf(GradientColors.ScrimClear, GradientColors.ScrimTile))

    val dineoutDeal: Brush = Brush.verticalGradient(listOf(GradientColors.DealStart, GradientColors.DealEnd))

    val all: List<Pair<String, Brush>> = listOf(
        "header" to header, "imagePlaceholder" to imagePlaceholder, "cardScrim" to cardScrim,
        "tileScrim" to tileScrim, "dineoutDeal" to dineoutDeal,
    )
}

fun Modifier.headerBackground(shape: Shape = RectangleShape): Modifier = background(AppGradients.header, shape)
