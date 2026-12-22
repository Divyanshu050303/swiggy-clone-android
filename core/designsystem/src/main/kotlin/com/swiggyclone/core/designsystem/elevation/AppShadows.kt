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

/** One CSS-like shadow layer (x, y, blur, spread, colour). */
@Immutable
data class AppShadowLayer(
    val x: Dp,
    val y: Dp,
    val blur: Dp,
    val spread: Dp,
    val color: Color,
    val inset: Boolean = false,
)

/** A stack of [AppShadowLayer]s. */
@Immutable
data class AppShadow(val layers: List<AppShadowLayer>) {
    constructor(vararg layers: AppShadowLayer) : this(layers.toList())
}

private fun layer(x: Int, y: Int, blur: Int, spread: Int, color: Color) =
    AppShadowLayer(x.dp, y.dp, blur.dp, spread.dp, color)

/** The five Figma effect styles (`Elevation/…`). */
object AppShadows {
    /** Elevation/Card — 0 2 12, neutral/950 8 %. Search bar, service tile. */
    val card = AppShadow(layer(0, 2, 12, 0, ShadowColors.Card))
    /** Elevation/Raised — 0 4 20, 12 %. */
    val raised = AppShadow(layer(0, 4, 20, 0, ShadowColors.Raised))
    /** Elevation/Sheet — 0 -4 24, 12 %. Bottom sheet. */
    val sheet = AppShadow(layer(0, -4, 24, 0, ShadowColors.Raised))
    /** Elevation/Floating — 0 8 24, 18 %. Cart bar, snackbar, dialog. */
    val floating = AppShadow(layer(0, 8, 24, 0, ShadowColors.Floating))
    /** Elevation/Brand — 0 6 16, orange/500 35 %. */
    val brand = AppShadow(layer(0, 6, 16, 0, ShadowColors.Brand))

    val all: List<Pair<String, AppShadow>> = listOf(
        "Card" to card, "Raised" to raised, "Sheet" to sheet, "Floating" to floating, "Brand" to brand,
    )
}

/** Draws [shadow] behind the content, clipped to [shape] (Compose `dropShadow` / `innerShadow`). */
fun Modifier.appShadow(shadow: AppShadow, shape: Shape): Modifier =
    shadow.layers.fold(this) { acc, l ->
        val s = Shadow(radius = l.blur, color = l.color, spread = l.spread, offset = DpOffset(l.x, l.y))
        if (l.inset) acc.innerShadow(shape, s) else acc.dropShadow(shape, s)
    }
