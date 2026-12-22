package com.swiggyclone.core.designsystem.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.elevation.AppShadows
import com.swiggyclone.core.designsystem.elevation.appShadow
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

/** Figma `Snackbar` › Tone. */
enum class AppSnackbarTone(@DrawableRes internal val icon: Int) {
    Neutral(AppIcons.Info), Success(AppIcons.Check), Error(AppIcons.Close), Offline(AppIcons.WifiOff),
}

/**
 * Figma `Snackbar` (6:137): `bg/inverse` bar, radius 12, Elevation/Floating; tone icon, message
 * (Body/Small, `text/inverse`) and an optional action (Label/Medium, `brand/primary`).
 */
@Composable
fun AppSnackbar(
    message: String,
    modifier: Modifier = Modifier,
    tone: AppSnackbarTone = AppSnackbarTone.Neutral,
    action: String? = null,
    onAction: () -> Unit = {},
    testTag: String = "snackbar",
) {
    val c = AppTheme.colors
    val iconTint = when (tone) {
        AppSnackbarTone.Success -> c.statusSuccess
        AppSnackbarTone.Error -> c.statusError
        else -> c.textInverse
    }
    Row(
        modifier.testTag(testTag).fillMaxWidth().appShadow(AppShadows.floating, AppShape.md).background(c.bgInverse, AppShape.md)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        DsIcon(tone.icon, 20.dp, iconTint)
        DsText(message, AppTextStyles.bodySmall, c.textInverse, Modifier.weight(1f), maxLines = 2)
        if (action != null) DsText(action, AppTextStyles.labelMedium, c.brandPrimary, Modifier.fadeClickable(onClick = onAction).testTag("$testTag.action"))
    }
}

/**
 * Figma `Dialog` (6:138): 312 dp card, radius 16, Elevation/Floating, padding 24/24/20; title
 * (Title/Large), body (Body/Medium, `text/secondary`) and stacked Primary + Secondary buttons.
 * Render it inside a `androidx.compose.ui.window.Dialog` or over a scrim.
 */
@Composable
fun AppDialog(
    title: String,
    body: String,
    confirm: String,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
    dismiss: String? = null,
    onDismiss: () -> Unit = {},
    testTag: String = "dialog",
) {
    val c = AppTheme.colors
    Column(
        modifier.testTag(testTag).width(312.dp).appShadow(AppShadows.floating, AppShape.lg).background(c.bgDefault, AppShape.lg)
            .padding(start = 24.dp, end = 24.dp, top = 24.dp, bottom = 20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        DsText(title, AppTextStyles.titleLarge, c.textPrimary)
        DsText(body, AppTextStyles.bodyMedium, c.textSecondary)
        Column(Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AppButton(confirm, onConfirm, testTag = "$testTag.confirm")
            if (dismiss != null) AppButton(dismiss, onDismiss, type = AppButtonType.Secondary, testTag = "$testTag.dismiss")
        }
    }
}

/**
 * Figma `Bottom sheet` (6:146) surface: 24 dp top corners, Elevation/Sheet, 36 × 4 handle, header with
 * title (Title/Large) + subtitle (Body/Small) and a 32 dp close button, divider, then [content].
 * Host it in M3 `ModalBottomSheet` (with `dragHandle = null`) or at the bottom of a screen.
 */
@Composable
fun AppBottomSheet(
    title: String,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    testTag: String = "bottom_sheet",
    content: @Composable () -> Unit,
) {
    val c = AppTheme.colors
    Column(modifier.testTag(testTag).fillMaxWidth().appShadow(AppShadows.sheet, AppShape.sheetTop).background(c.bgDefault, AppShape.sheetTop).padding(bottom = 16.dp)) {
        Box(Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 4.dp), contentAlignment = Alignment.Center) {
            Box(Modifier.size(36.dp, 4.dp).background(c.borderStrong, RoundedCornerShape(2.dp)))
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                DsText(title, AppTextStyles.titleLarge, c.textPrimary)
                if (subtitle != null) DsText(subtitle, AppTextStyles.bodySmall, c.textSecondary)
            }
            Box(Modifier.size(32.dp).background(c.bgSubtle, CircleShape).fadeClickable(onClick = onClose).testTag("$testTag.close"), contentAlignment = Alignment.Center) {
                DsIcon(AppIcons.Close, 18.dp, c.textPrimary, contentDescription = "Close")
            }
        }
        Box(Modifier.fillMaxWidth().height(1.dp).background(c.borderDefault))
        Box(Modifier.padding(16.dp)) { content() }
    }
}

/** A pulsing `bg/subtle` placeholder block ("Bone" in Figma `Skeleton`). */
@Composable
fun AppSkeleton(modifier: Modifier = Modifier, shape: Shape = RoundedCornerShape(6.dp)) {
    val alpha by rememberInfiniteTransition(label = "skeleton").animateFloat(
        initialValue = 1f, targetValue = 0.5f, animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse), label = "alpha",
    )
    Box(modifier.alpha(alpha).background(AppTheme.colors.bgSubtle, shape))
}

/** Figma `Skeleton / Restaurant card` (6:159): 200 dp media bone + three text bones (180 / 140 / 240). */
@Composable
fun AppRestaurantCardSkeleton(modifier: Modifier = Modifier, testTag: String = "skeleton") {
    Column(modifier.testTag(testTag).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        AppSkeleton(Modifier.fillMaxWidth().height(200.dp), AppShape.lg)
        AppSkeleton(Modifier.size(180.dp, 18.dp))
        AppSkeleton(Modifier.size(140.dp, 14.dp))
        AppSkeleton(Modifier.size(240.dp, 14.dp))
    }
}

/** Figma `Empty state` › Kind. */
enum class AppEmptyKind(@DrawableRes internal val icon: Int) { EmptyCart(AppIcons.Bag), Offline(AppIcons.WifiOff), Unserviceable(AppIcons.Location), NoResults(AppIcons.Search) }

/**
 * Figma `Empty state` (6:196): 120 dp `brand/subtle` circle with a 56 dp icon, title (Title/Large),
 * body (Body/Medium) and an optional Secondary button (260 dp).
 */
@Composable
fun AppEmptyState(
    title: String,
    body: String,
    modifier: Modifier = Modifier,
    kind: AppEmptyKind = AppEmptyKind.EmptyCart,
    action: String? = null,
    onAction: () -> Unit = {},
    illustrationSize: Dp = 120.dp,
    testTag: String = "empty_state",
) {
    val c = AppTheme.colors
    Column(
        modifier.testTag(testTag).fillMaxWidth().padding(vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(Modifier.size(illustrationSize).background(c.brandSubtle, CircleShape), contentAlignment = Alignment.Center) {
            DsIcon(kind.icon, illustrationSize * 0.47f, c.brandPrimary)
        }
        Text(title, style = AppTextStyles.titleLarge, color = c.textPrimary, textAlign = TextAlign.Center, modifier = Modifier.width(280.dp))
        Text(body, style = AppTextStyles.bodyMedium, color = c.textSecondary, textAlign = TextAlign.Center, modifier = Modifier.width(280.dp))
        if (action != null) AppButton(action, onAction, Modifier.padding(top = 8.dp).width(260.dp), type = AppButtonType.Secondary, fullWidth = false, testTag = "$testTag.action")
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 1200)
@Composable
private fun AppFeedbackPreview() {
    AppTheme(darkTheme = false) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            AppSnackbar("Coupon AXIS125 applied", action = "Undo")
            AppSnackbar("Item added to cart", tone = AppSnackbarTone.Success)
            AppDialog("Items already in cart", "Your cart contains items from Meghana Foods. Discard and add from this restaurant?", "Yes, start afresh", {}, dismiss = "No")
            AppBottomSheet("Paneer Butter Masala", {}, subtitle = "Customise as per your taste") { AppOptionRow("Full (serves 2)", true, {}, price = "₹289") }
            AppRestaurantCardSkeleton()
            AppEmptyState("Your cart is empty", "You can go to home page to view more restaurants", action = "See restaurants near you")
        }
    }
}
