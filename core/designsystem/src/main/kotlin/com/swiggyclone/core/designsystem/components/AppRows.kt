package com.swiggyclone.core.designsystem.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

/** Figma `List row` (5:333): 22 dp icon, title (Title/Small) + subtitle (Caption), chevron. 14 dp vertical padding. */
@Composable
fun AppListRow(
    title: String,
    @DrawableRes icon: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    showChevron: Boolean = true,
    testTag: String = "list_row",
) {
    val c = AppTheme.colors
    Row(
        modifier.testTag(testTag).fillMaxWidth().fadeClickable(onClick = onClick).padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        DsIcon(icon, 22.dp, c.textPrimary)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            DsText(title, AppTextStyles.titleSmall, c.textPrimary, maxLines = 1)
            if (subtitle != null) DsText(subtitle, AppTextStyles.caption, c.textSecondary, maxLines = 1)
        }
        if (showChevron) DsIcon(AppIcons.ChevronRight, 20.dp, c.textSecondary)
    }
}

/** Figma `Bill row` › Kind. */
enum class AppBillRowKind { Default, Strike, Total }

/**
 * Figma `Bill row` (5:352): label (Body/Medium, `text/secondary`) and value. Strike shows the old value
 * struck through plus a green "FREE"-style value; Total uses Title/Medium for both.
 */
@Composable
fun AppBillRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    kind: AppBillRowKind = AppBillRowKind.Default,
    was: String? = null,
    testTag: String = "bill_row",
) {
    val c = AppTheme.colors
    val total = kind == AppBillRowKind.Total
    Row(
        modifier.testTag(testTag).fillMaxWidth().padding(top = if (total) 12.dp else 4.dp, bottom = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        DsText(label, if (total) AppTextStyles.titleMedium else AppTextStyles.bodyMedium, if (total) c.textPrimary else c.textSecondary, Modifier.weight(1f), maxLines = 1)
        if (kind == AppBillRowKind.Strike) {
            if (was != null) Text(was, style = AppTextStyles.bodyMedium.copy(textDecoration = TextDecoration.LineThrough), color = c.textTertiary)
            DsText(value, AppTextStyles.labelMedium, c.statusSuccess)
        } else {
            DsText(value, if (total) AppTextStyles.titleMedium else AppTextStyles.bodyMedium, c.textPrimary)
        }
    }
}

/**
 * Figma `Option row` (6:224): veg mark, label (Body/Medium), price (`text/secondary`) and a radio or
 * checkbox [AppSelectionControl]. Used in customisation sheets.
 */
@Composable
fun AppOptionRow(
    label: String,
    checked: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    price: String? = null,
    veg: Boolean? = true,
    radio: Boolean = true,
    testTag: String = "option_row",
) {
    val c = AppTheme.colors
    Row(
        modifier.testTag(testTag).fillMaxWidth().fadeClickable(onClick = onClick).padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (veg != null) AppVegMark(veg)
        DsText(label, AppTextStyles.bodyMedium, c.textPrimary, Modifier.weight(1f), maxLines = 1)
        if (price != null) DsText(price, AppTextStyles.bodyMedium, c.textSecondary)
        AppSelectionControl(checked, radio = radio, testTag = "$testTag.control")
    }
}

/** Figma `Payment method row` › State. */
enum class AppPaymentState { Default, Selected, Unavailable }

/**
 * Figma `Payment method row` (6:251): radius 12 card, 40 dp `bg/subtle` logo box with icon, title
 * (Title/Small) + subtitle (Caption), radio. Selected = 1.5 dp `brand/primary` border; Unavailable greys text.
 */
@Composable
fun AppPaymentMethodRow(
    title: String,
    subtitle: String,
    @DrawableRes icon: Int,
    state: AppPaymentState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "payment_row",
) {
    val c = AppTheme.colors
    val selected = state == AppPaymentState.Selected
    val off = state == AppPaymentState.Unavailable
    Row(
        modifier.testTag(testTag).fillMaxWidth().background(c.bgDefault, AppShape.md)
            .border(if (selected) 1.5.dp else 1.dp, if (selected) c.brandPrimary else c.borderDefault, AppShape.md)
            .fadeClickable(enabled = !off, onClick = onClick).padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(Modifier.size(40.dp).background(c.bgSubtle, AppShape.sm), contentAlignment = Alignment.Center) { DsIcon(icon, 22.dp, if (off) c.textDisabled else c.textPrimary) }
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            DsText(title, AppTextStyles.titleSmall, if (off) c.textDisabled else c.textPrimary, maxLines = 1)
            DsText(subtitle, AppTextStyles.caption, if (off) c.textDisabled else c.textSecondary, maxLines = 1)
        }
        AppSelectionControl(selected, testTag = "$testTag.radio")
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun AppRowsPreview() {
    AppTheme(darkTheme = false) {
        Column(Modifier.padding(16.dp)) {
            AppListRow("Apply Coupon", AppIcons.Offer, {}, subtitle = "Save ₹125 with AXIS125")
            AppBillRow("Item Total", "₹578")
            AppBillRow("Delivery Fee | 2.4 kms", "FREE", kind = AppBillRowKind.Strike, was = "₹38")
            AppBillRow("To Pay", "₹612", kind = AppBillRowKind.Total)
            AppOptionRow("Full (serves 2)", true, {}, price = "₹289")
            AppOptionRow("Extra cheese", false, {}, price = "₹40", radio = false)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AppPaymentMethodRow("Swiggy UPI", "Pay with UPI PIN — no app switch", AppIcons.Bank, AppPaymentState.Selected, {})
                AppPaymentMethodRow("Cash on Delivery", "Not available for this order", AppIcons.Cash, AppPaymentState.Unavailable, {})
            }
        }
    }
}
