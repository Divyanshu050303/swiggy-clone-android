package com.swiggyclone.core.designsystem.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

/** Figma `Chip` › Kind. */
enum class AppChipKind { Text, LeadingIcon, Dropdown }

/**
 * Figma `Chip` (4:112): pill, 34 dp, Body/Small. Default = `bg/default` + `border/default`;
 * Selected = `brand/tint` + 1.5 dp `border/brand`, and a Text chip shows a close icon when selected.
 */
@Composable
fun AppChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    kind: AppChipKind = AppChipKind.Text,
    @DrawableRes icon: Int = AppIcons.Sliders,
    testTag: String = "chip",
) {
    val c = AppTheme.colors
    val bg = if (selected) c.brandTint else c.bgDefault
    val stroke = if (selected) c.borderBrand else c.borderDefault
    Row(
        modifier.testTag(testTag).height(34.dp).background(bg, AppShape.full).border(if (selected) 1.5.dp else 1.dp, stroke, AppShape.full)
            .fadeClickable(onClick = onClick).padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        if (kind == AppChipKind.LeadingIcon) DsIcon(icon, 16.dp, c.textPrimary)
        DsText(label, AppTextStyles.bodySmall, c.textPrimary, maxLines = 1)
        when {
            kind == AppChipKind.Dropdown -> DsIcon(AppIcons.ChevronDown, 16.dp, c.textPrimary)
            kind == AppChipKind.Text && selected -> DsIcon(AppIcons.Close, 14.dp, c.textPrimary)
        }
    }
}

/** Figma `Tag` › Type. */
enum class AppTagType { Bestseller, FreeDelivery, PureVeg, Bolt, Promoted }

/**
 * Figma `Tag` (4:132): 18 dp, radius 8, Overline text. Colours per type:
 * Bestseller warning, Free delivery subtle + One icon, Pure veg success + leaf, Bolt brand + bolt, Promoted tertiary.
 */
@Composable
fun AppTag(type: AppTagType, modifier: Modifier = Modifier, label: String? = null, testTag: String = "tag") {
    val c = AppTheme.colors
    data class Spec(val bg: Color, val fg: Color, val icon: Int?, val text: String)
    val s = when (type) {
        AppTagType.Bestseller -> Spec(c.statusWarningSubtle, c.statusWarning, AppIcons.Star, "Bestseller")
        AppTagType.FreeDelivery -> Spec(c.bgSubtle, c.textPrimary, AppIcons.One, "Free delivery")
        AppTagType.PureVeg -> Spec(c.statusSuccessSubtle, c.foodVeg, AppIcons.Leaf, "Pure veg")
        AppTagType.Bolt -> Spec(c.brandSubtle, c.textBrand, AppIcons.Bolt, "10 mins")
        AppTagType.Promoted -> Spec(c.bgSubtle, c.textTertiary, null, "Promoted")
    }
    Row(
        modifier.testTag(testTag).height(18.dp).background(s.bg, AppShape.sm).padding(start = 6.dp, end = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        s.icon?.let { DsIcon(it, 12.dp, s.fg) }
        DsText(label ?: s.text, AppTextStyles.overline, s.fg, maxLines = 1)
    }
}

/** Figma `One badge` (20:158): orange pill with "one" in Title/Small, white. */
@Composable
fun AppOneBadge(modifier: Modifier = Modifier, testTag: String = "one_badge") {
    val c = AppTheme.colors
    Box(modifier.testTag(testTag).background(c.brandPrimary, AppShape.full).padding(start = 7.dp, end = 7.dp, top = 2.dp, bottom = 3.dp)) {
        DsText("one", AppTextStyles.titleSmall, c.textOnDark)
    }
}

/**
 * Figma `Segmented toggle` (20:176): `bg/subtle` pill, 4 dp inset, selected segment `bg/default`
 * with `text/brand`; others `text/secondary`. Overline labels.
 */
@Composable
fun AppSegmentedToggle(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "segmented",
) {
    val c = AppTheme.colors
    Row(modifier.testTag(testTag).height(38.dp).background(c.bgSubtle, AppShape.full).padding(4.dp)) {
        options.forEachIndexed { i, label ->
            val sel = i == selectedIndex
            Box(
                Modifier.weight(1f).height(30.dp).background(if (sel) c.bgDefault else Color.Transparent, AppShape.full)
                    .fadeClickable { onSelect(i) }.testTag("$testTag.$i"),
                contentAlignment = Alignment.Center,
            ) { DsText(label, AppTextStyles.overline, if (sel) c.textBrand else c.textSecondary, maxLines = 1) }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun AppChipsPreview() {
    AppTheme(darkTheme = false) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppChip("Ratings 4.0+", false, {})
                AppChip("Ratings 4.0+", true, {})
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppChip("Filter", false, {}, kind = AppChipKind.LeadingIcon)
                AppChip("Sort by", true, {}, kind = AppChipKind.Dropdown)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) { AppTagType.entries.take(3).forEach { AppTag(it) } }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) { AppTagType.entries.drop(3).forEach { AppTag(it) }; AppOneBadge() }
            AppSegmentedToggle(listOf("Min Rs. 100 off", "Fast delivery"), 0, {})
            Box(Modifier.size(1.dp))
        }
    }
}
