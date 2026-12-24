package com.swiggyclone.core.designsystem.typography

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.swiggyclone.core.designsystem.R

val Figtree = FontFamily(
    Font(R.font.core_designsystem_figtree_regular, FontWeight.Normal),
    Font(R.font.core_designsystem_figtree_medium, FontWeight.Medium),
    Font(R.font.core_designsystem_figtree_semibold, FontWeight.SemiBold),
    Font(R.font.core_designsystem_figtree_bold, FontWeight.Bold),
    Font(R.font.core_designsystem_figtree_extrabold, FontWeight.ExtraBold),
)

private val Tight: TextUnit = (-0.015).em

private val Tighter: TextUnit = (-0.02).em

private fun style(size: Int, lineHeight: Int, weight: FontWeight, letterSpacing: TextUnit = 0.sp) = TextStyle(
    fontFamily = Figtree,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
    letterSpacing = letterSpacing,
    platformStyle = PlatformTextStyle(includeFontPadding = false),
    lineHeightStyle = LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.None),
)

@Immutable
object AppTextStyles {

    val displayLarge = style(32, 40, FontWeight.ExtraBold, Tight)

    val headlineLarge = style(24, 30, FontWeight.ExtraBold, Tight)

    val headlineMedium = style(20, 26, FontWeight.ExtraBold, Tight)

    val titleLarge = style(18, 24, FontWeight.Bold, Tight)

    val titleMedium = style(16, 22, FontWeight.Bold, Tight)

    val titleSmall = style(14, 20, FontWeight.Bold, Tight)

    val bodyLarge = style(16, 24, FontWeight.Medium)

    val bodyMedium = style(14, 20, FontWeight.Medium)

    val bodySmall = style(13, 18, FontWeight.Medium)

    val labelLarge = style(14, 20, FontWeight.ExtraBold)

    val labelMedium = style(12, 16, FontWeight.Bold)

    val caption = style(12, 16, FontWeight.Medium)

    val overline = style(11, 14, FontWeight.ExtraBold, 0.6.sp)

    val offerLarge = style(20, 22, FontWeight.ExtraBold, Tighter)

    val offerSmall = style(14, 16, FontWeight.ExtraBold, Tighter)

    val uppercase: Set<TextStyle> = setOf(overline, offerLarge, offerSmall)

    val all: List<Pair<String, TextStyle>> = listOf(
        "Display/Large" to displayLarge, "Headline/Large" to headlineLarge, "Headline/Medium" to headlineMedium,
        "Title/Large" to titleLarge, "Title/Medium" to titleMedium, "Title/Small" to titleSmall,
        "Body/Large" to bodyLarge, "Body/Medium" to bodyMedium, "Body/Small" to bodySmall,
        "Label/Large" to labelLarge, "Label/Medium" to labelMedium, "Caption" to caption,
        "Overline" to overline, "Offer/Large" to offerLarge, "Offer/Small" to offerSmall,
    )
}

fun String.casedFor(style: TextStyle): String = if (style in AppTextStyles.uppercase) uppercase() else this

val LocalAppTypography = staticCompositionLocalOf { AppTextStyles }

val AppTypography = Typography(
    displayLarge = AppTextStyles.displayLarge,
    headlineLarge = AppTextStyles.headlineLarge,
    headlineMedium = AppTextStyles.headlineMedium,
    titleLarge = AppTextStyles.titleLarge,
    titleMedium = AppTextStyles.titleMedium,
    titleSmall = AppTextStyles.titleSmall,
    bodyLarge = AppTextStyles.bodyLarge,
    bodyMedium = AppTextStyles.bodyMedium,
    bodySmall = AppTextStyles.bodySmall,
    labelLarge = AppTextStyles.labelLarge,
    labelMedium = AppTextStyles.labelMedium,
    labelSmall = AppTextStyles.caption,
)
