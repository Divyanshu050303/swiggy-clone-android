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

/** Figtree (SIL OFL 1.1, see `core/designsystem/FIGTREE_OFL.txt`), static instances. */
val Figtree = FontFamily(
    Font(R.font.core_designsystem_figtree_regular, FontWeight.Normal),
    Font(R.font.core_designsystem_figtree_medium, FontWeight.Medium),
    Font(R.font.core_designsystem_figtree_semibold, FontWeight.SemiBold),
    Font(R.font.core_designsystem_figtree_bold, FontWeight.Bold),
    Font(R.font.core_designsystem_figtree_extrabold, FontWeight.ExtraBold),
)

/** Figma "-1.5 %" letter spacing. */
private val Tight: TextUnit = (-0.015).em

/** Figma "-2 %" letter spacing (offer styles). */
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

/**
 * The 15 Figma text styles (page "11 · Typography"). Names follow Figma: `Title/Large` → [titleLarge].
 * Styles whose Figma text case is UPPER ([overline], [offerLarge], [offerSmall]) are listed in
 * [uppercase]; components upper-case their strings for those (Compose has no text-case attribute).
 */
@Immutable
object AppTextStyles {
    /** Display/Large — Figtree ExtraBold 32/40, -1.5 %. */
    val displayLarge = style(32, 40, FontWeight.ExtraBold, Tight)
    /** Headline/Large — ExtraBold 24/30, -1.5 %. */
    val headlineLarge = style(24, 30, FontWeight.ExtraBold, Tight)
    /** Headline/Medium — ExtraBold 20/26, -1.5 %. */
    val headlineMedium = style(20, 26, FontWeight.ExtraBold, Tight)
    /** Title/Large — Bold 18/24, -1.5 %. */
    val titleLarge = style(18, 24, FontWeight.Bold, Tight)
    /** Title/Medium — Bold 16/22, -1.5 %. */
    val titleMedium = style(16, 22, FontWeight.Bold, Tight)
    /** Title/Small — Bold 14/20, -1.5 %. */
    val titleSmall = style(14, 20, FontWeight.Bold, Tight)
    /** Body/Large — Medium 16/24. */
    val bodyLarge = style(16, 24, FontWeight.Medium)
    /** Body/Medium — Medium 14/20. */
    val bodyMedium = style(14, 20, FontWeight.Medium)
    /** Body/Small — Medium 13/18. */
    val bodySmall = style(13, 18, FontWeight.Medium)
    /** Label/Large — ExtraBold 14/20 (buttons). */
    val labelLarge = style(14, 20, FontWeight.ExtraBold)
    /** Label/Medium — Bold 12/16. */
    val labelMedium = style(12, 16, FontWeight.Bold)
    /** Caption — Medium 12/16. */
    val caption = style(12, 16, FontWeight.Medium)
    /** Overline — ExtraBold 11/14, +0.6 px, UPPER. */
    val overline = style(11, 14, FontWeight.ExtraBold, 0.6.sp)
    /** Offer/Large — ExtraBold 20/22, -2 %, UPPER. */
    val offerLarge = style(20, 22, FontWeight.ExtraBold, Tighter)
    /** Offer/Small — ExtraBold 14/16, -2 %, UPPER. */
    val offerSmall = style(14, 16, FontWeight.ExtraBold, Tighter)

    /** Styles that Figma renders upper-case. */
    val uppercase: Set<TextStyle> = setOf(overline, offerLarge, offerSmall)

    /** Every style with its Figma name, for the catalog. */
    val all: List<Pair<String, TextStyle>> = listOf(
        "Display/Large" to displayLarge, "Headline/Large" to headlineLarge, "Headline/Medium" to headlineMedium,
        "Title/Large" to titleLarge, "Title/Medium" to titleMedium, "Title/Small" to titleSmall,
        "Body/Large" to bodyLarge, "Body/Medium" to bodyMedium, "Body/Small" to bodySmall,
        "Label/Large" to labelLarge, "Label/Medium" to labelMedium, "Caption" to caption,
        "Overline" to overline, "Offer/Large" to offerLarge, "Offer/Small" to offerSmall,
    )
}

/** Applies the Figma text case of [style] to this string. */
fun String.casedFor(style: TextStyle): String = if (style in AppTextStyles.uppercase) uppercase() else this

/** Provided by `AppTheme`. */
val LocalAppTypography = staticCompositionLocalOf { AppTextStyles }

/** Material 3 typography mapped onto the Figma styles. */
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
