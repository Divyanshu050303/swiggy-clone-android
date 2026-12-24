package com.swiggyclone.core.designsystem.shapes

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

object AppRadius {

    val xs = 4.dp

    val sm = 8.dp

    val md = 12.dp

    val lg = 16.dp

    val xl = 20.dp

    val xxl = 24.dp

    val full = 999.dp

    val all = listOf("xs" to xs, "sm" to sm, "md" to md, "lg" to lg, "xl" to xl, "2xl" to xxl, "full" to full)
}

object AppShape {
    val xs = RoundedCornerShape(AppRadius.xs)
    val sm = RoundedCornerShape(AppRadius.sm)
    val md = RoundedCornerShape(AppRadius.md)
    val lg = RoundedCornerShape(AppRadius.lg)
    val xl = RoundedCornerShape(AppRadius.xl)
    val xxl = RoundedCornerShape(AppRadius.xxl)
    val full = CircleShape

    val sheetTop = RoundedCornerShape(topStart = AppRadius.xxl, topEnd = AppRadius.xxl)

    val tabTop = RoundedCornerShape(topStart = AppRadius.lg, topEnd = AppRadius.lg)
}

val AppShapes = Shapes(
    extraSmall = AppShape.xs,
    small = AppShape.sm,
    medium = AppShape.md,
    large = AppShape.lg,
    extraLarge = AppShape.xxl,
)
