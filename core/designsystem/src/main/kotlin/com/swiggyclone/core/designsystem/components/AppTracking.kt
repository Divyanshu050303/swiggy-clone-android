package com.swiggyclone.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

/** Figma `Tracking step` › State. */
enum class AppTrackingStepState { Done, Current, Upcoming }

/**
 * Figma `Tracking step` (6:276): 22 dp dot on a rail with a 2 × 30 connector, title (Title/Small) +
 * subtitle (Caption). Done = green check dot; Current = `brand/subtle` ring with a brand dot; Upcoming = grey ring.
 */
@Composable
fun AppTrackingStep(
    title: String,
    subtitle: String,
    state: AppTrackingStepState,
    modifier: Modifier = Modifier,
    last: Boolean = false,
    testTag: String = "tracking_step",
) {
    val c = AppTheme.colors
    Row(modifier.testTag(testTag).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Column(Modifier.width(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            when (state) {
                AppTrackingStepState.Done -> Box(Modifier.size(22.dp).background(c.statusSuccess, CircleShape), contentAlignment = Alignment.Center) {
                    DsIcon(AppIcons.Check, 14.dp, c.textOnDark)
                }
                AppTrackingStepState.Current -> Box(
                    Modifier.size(22.dp).background(c.brandSubtle, CircleShape).border(2.dp, c.brandPrimary, CircleShape),
                    contentAlignment = Alignment.Center,
                ) { Box(Modifier.size(8.dp).background(c.brandPrimary, CircleShape)) }
                AppTrackingStepState.Upcoming -> Box(Modifier.size(22.dp).background(c.bgDefault, CircleShape).border(2.dp, c.borderStrong, CircleShape))
            }
            if (!last) Box(Modifier.size(2.dp, 30.dp).background(if (state == AppTrackingStepState.Done) c.statusSuccess else c.borderDefault))
        }
        Column(Modifier.padding(top = 1.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            DsText(title, AppTextStyles.titleSmall, if (state == AppTrackingStepState.Upcoming) c.textTertiary else c.textPrimary)
            DsText(subtitle, AppTextStyles.caption, c.textSecondary)
        }
    }
}

/**
 * Figma `Tracking status card` (20:218): radius 20 card. Status tag (Overline, green) + title
 * (Headline/Medium) + subtitle (Body/Small), a 60 dp `food/add-strong` ETA box, a divider, then an
 * "Add delivery instructions" row with partner avatar and call button.
 */
@Composable
fun AppTrackingStatusCard(
    status: String,
    title: String,
    subtitle: String,
    etaMinutes: Int,
    modifier: Modifier = Modifier,
    onInstructions: () -> Unit = {},
    onCall: () -> Unit = {},
    testTag: String = "tracking_card",
) {
    val c = AppTheme.colors
    Column(
        modifier.testTag(testTag).fillMaxWidth().background(c.bgDefault, AppShape.xl).padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    DsIcon(AppIcons.Check, 12.dp, c.statusSuccess)
                    DsText(status, AppTextStyles.overline, c.statusSuccess)
                }
                DsText(title, AppTextStyles.headlineMedium, c.textPrimary)
                DsText(subtitle, AppTextStyles.bodySmall, c.textSecondary, maxLines = 2)
            }
            Column(
                Modifier.size(60.dp).background(c.foodAddStrong, RoundedCornerShape(14.dp)).testTag("$testTag.eta"),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                DsText("$etaMinutes", AppTextStyles.headlineMedium, c.textOnDark)
                DsText("mins", AppTextStyles.caption, c.textOnDark)
            }
        }
        Box(Modifier.fillMaxWidth().height(1.dp).background(c.borderDefault))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.weight(1f).fadeClickable(onClick = onInstructions).testTag("$testTag.instructions"), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                DsIcon(AppIcons.Plus, 18.dp, c.textPrimary)
                DsText("Add delivery instructions", AppTextStyles.bodySmall, c.textPrimary, maxLines = 1)
            }
            Box(Modifier.size(28.dp).background(c.brandSubtle, CircleShape))
            Box(Modifier.size(28.dp).background(c.brandTint, CircleShape).fadeClickable(onClick = onCall).testTag("$testTag.call"), contentAlignment = Alignment.Center) {
                DsIcon(AppIcons.Phone, 16.dp, c.brandPrimary)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, backgroundColor = 0xFFF0F0F5)
@Composable
private fun AppTrackingPreview() {
    AppTheme(darkTheme = false) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            AppTrackingStatusCard("On time", "Preparing your order", "Delivery partner is waiting at the restaurant", 15)
            Column {
                AppTrackingStep("Order received", "8:42 PM", AppTrackingStepState.Done)
                AppTrackingStep("Preparing your food", "Meghana Foods is cooking your order", AppTrackingStepState.Current)
                AppTrackingStep("Valet on the way", "Expected 9:05 PM", AppTrackingStepState.Upcoming, last = true)
            }
        }
    }
}
