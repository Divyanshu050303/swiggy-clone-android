package com.swiggyclone.core.designsystem.shapes

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/** Figma "Radius" collection. */
object AppRadius {
    /** `radius/xs` 4. */
    val xs = 4.dp
    /** `radius/sm` 8. */
    val sm = 8.dp
    /** `radius/md` 12 — buttons, fields, add button. */
    val md = 12.dp
    /** `radius/lg` 16 — card media, offer card. */
    val lg = 16.dp
    /** `radius/xl` 20 — service tile, tracking card. */
    val xl = 20.dp
    /** `radius/2xl` 24 — bottom sheet. */
    val xxl = 24.dp
    /** `radius/full` 999 — pills. */
    val full = 999.dp

    val all = listOf("xs" to xs, "sm" to sm, "md" to md, "lg" to lg, "xl" to xl, "2xl" to xxl, "full" to full)
}

/** Shapes built from [AppRadius]. */
object AppShape {
    val xs = RoundedCornerShape(AppRadius.xs)
    val sm = RoundedCornerShape(AppRadius.sm)
    val md = RoundedCornerShape(AppRadius.md)
    val lg = RoundedCornerShape(AppRadius.lg)
    val xl = RoundedCornerShape(AppRadius.xl)
    val xxl = RoundedCornerShape(AppRadius.xxl)
    val full = CircleShape

    /** Bottom sheet: 24 on the top corners only. */
    val sheetTop = RoundedCornerShape(topStart = AppRadius.xxl, topEnd = AppRadius.xxl)

    /** Service tab on the home header: 16 on the top corners only. */
    val tabTop = RoundedCornerShape(topStart = AppRadius.lg, topEnd = AppRadius.lg)
}

/** Material 3 shapes. */
val AppShapes = Shapes(
    extraSmall = AppShape.xs,
    small = AppShape.sm,
    medium = AppShape.md,
    large = AppShape.lg,
    extraLarge = AppShape.xxl,
)
