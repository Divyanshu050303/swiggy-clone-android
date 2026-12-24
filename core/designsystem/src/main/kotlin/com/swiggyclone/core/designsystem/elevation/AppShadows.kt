package com.swiggyclone.core.designsystem.elevation

import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.color.ShadowColors

@Immutable
data class AppShadowLayer(
    val x: Dp,
    val y: Dp,
    val blur: Dp,
    val spread: Dp,
    val color: Color,
    val inset: Boolean = false,
)

@Immutable
data class AppShadow(val layers: List<AppShadowLayer>) {
    constructor(vararg layers: AppShadowLayer) : this(layers.toList())
}

private fun layer(x: Int, y: Int, blur: Int, spread: Int, color: Color) =
    AppShadowLayer(x.dp, y.dp, blur.dp, spread.dp, color)

object AppShadows {

    val card = AppShadow(layer(0, 2, 12, 0, ShadowColors.Card))

    val raised = AppShadow(layer(0, 4, 20, 0, ShadowColors.Raised))

    val sheet = AppShadow(layer(0, -4, 24, 0, ShadowColors.Raised))

    val floating = AppShadow(layer(0, 8, 24, 0, ShadowColors.Floating))

    val brand = AppShadow(layer(0, 6, 16, 0, ShadowColors.Brand))

    val all: List<Pair<String, AppShadow>> = listOf(
        "Card" to card, "Raised" to raised, "Sheet" to sheet, "Floating" to floating, "Brand" to brand,
    )
}

fun Modifier.appShadow(shadow: AppShadow, shape: Shape): Modifier =
    shadow.layers.fold(this) { acc, l ->
        val s = Shadow(radius = l.blur, color = l.color, spread = l.spread, offset = DpOffset(l.x, l.y))
        if (l.inset) acc.innerShadow(shape, s) else acc.dropShadow(shape, s)
    }
