package com.swiggyclone.core.designsystem.layout

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.coerceIn
import androidx.compose.ui.unit.dp

object AppLayout {
    val MaxContentWidth: Dp = 480.dp
}

fun Modifier.contentWidth(max: Dp = AppLayout.MaxContentWidth): Modifier = widthIn(max = max).fillMaxWidth()

@Composable
fun screenHeightFraction(fraction: Float, min: Dp, max: Dp): Dp =
    (LocalConfiguration.current.screenHeightDp * fraction).dp.coerceIn(min, max)
