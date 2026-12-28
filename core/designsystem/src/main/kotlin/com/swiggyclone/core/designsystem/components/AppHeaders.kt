package com.swiggyclone.core.designsystem.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.R
import com.swiggyclone.core.designsystem.color.AppPalette
import com.swiggyclone.core.designsystem.color.GradientColors
import com.swiggyclone.core.designsystem.gradient.headerBackground
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

@Composable
fun AppLocationHeader(
    label: String,
    address: String,
    onLocationClick: () -> Unit,
    onAvatarClick: () -> Unit,
    modifier: Modifier = Modifier,
    onDark: Boolean = false,
    testTag: String = "location_header",
) {
    val c = AppTheme.colors
    val primary = if (onDark) c.textOnDark else c.textPrimary
    val secondary = if (onDark) c.headerTextMuted else c.textSecondary
    val pin = if (onDark) c.textOnDark else c.brandPrimary
    Row(
        modifier.testTag(testTag).fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Column(Modifier.weight(1f).fadeClickable(onClick = onLocationClick).testTag("$testTag.location")) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                DsIcon(AppIcons.LocationFilled, 20.dp, pin)
                DsText(label, AppTextStyles.headlineMedium, primary, maxLines = 1)
                DsIcon(AppIcons.ChevronDown, 20.dp, primary)
            }
            DsText(address, AppTextStyles.bodySmall, secondary, maxLines = 1)
        }
        Box(
            Modifier.size(36.dp).background(c.bgDefault, CircleShape).border(1.dp, c.borderDefault, CircleShape)
                .fadeClickable(onClick = onAvatarClick).testTag("$testTag.avatar"),
            contentAlignment = Alignment.Center,
        ) { DsIcon(AppIcons.User, 20.dp, c.textPrimary) }
    }
}

@Composable
fun AppSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    action: String? = null,
    onAction: () -> Unit = {},
    testTag: String = "section_header",
) {
    val c = AppTheme.colors
    Row(modifier.testTag(testTag).fillMaxWidth().heightIn(min = 28.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        DsText(title, AppTextStyles.titleLarge, c.textPrimary, Modifier.weight(1f), maxLines = 1)
        if (action != null) DsText(action, AppTextStyles.labelMedium, c.textBrand, Modifier.fadeClickable(onClick = onAction).testTag("$testTag.action"))
    }
}

@Composable
fun AppCuisineCircle(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    imageUrl: String? = null,
    testTag: String = "cuisine",
) {
    val c = AppTheme.colors
    Column(
        modifier.testTag(testTag).width(80.dp).fadeClickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        val img = Modifier.size(80.dp)
        DsImage(imageUrl, if (selected) img.border(2.5.dp, c.borderBrand, CircleShape) else img, CircleShape)
        DsText(label, if (selected) AppTextStyles.labelMedium else AppTextStyles.bodySmall, if (selected) c.textBrand else c.textSecondary, maxLines = 1)
    }
}

@Composable
fun AppServiceTab(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    imageUrl: String? = null,
    testTag: String = "service_tab",
) {
    val c = AppTheme.colors
    Column(
        modifier.testTag(testTag).width(76.dp).background(if (selected) c.headerTabSelected else AppPalette.White.copy(alpha = 0.08f), AppShape.tabTop)
            .fadeClickable(onClick = onClick).padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Box(Modifier.size(40.dp).background(GradientColors.ServiceArt, CircleShape)) { if (imageUrl != null) DsImage(imageUrl, Modifier.size(40.dp), CircleShape) }
        DsText(label, AppTextStyles.labelMedium, c.textOnDark, maxLines = 1)
    }
}

@Composable
fun AppTopAppBar(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    @DrawableRes actionIcon: Int? = null,
    onAction: () -> Unit = {},
    testTag: String = "top_app_bar",
) {
    val c = AppTheme.colors
    Row(
        modifier.testTag(testTag).fillMaxWidth().heightIn(min = 56.dp).background(c.bgDefault).padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        DsIcon(AppIcons.ArrowLeft, 24.dp, c.textPrimary, Modifier.fadeClickable(onClick = onBack).testTag("$testTag.back"), stringResource(R.string.ds_back))
        Column(Modifier.weight(1f)) {
            DsText(title, AppTextStyles.titleMedium, c.textPrimary, maxLines = 1)
            if (subtitle != null) DsText(subtitle, AppTextStyles.caption, c.textSecondary, maxLines = 1)
        }
        if (actionIcon != null) DsIcon(actionIcon, 22.dp, c.textPrimary, Modifier.fadeClickable(onClick = onAction).testTag("$testTag.action"))
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun AppHeadersPreview() {
    AppTheme(darkTheme = false) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            AppLocationHeader("Home", "HSR Layout, Sector 2, Bengaluru", {}, {})
            Column(Modifier.headerBackground()) {
                AppLocationHeader("Home", "HSR Layout, Sector 2, Bengaluru", {}, {}, onDark = true)
                Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppServiceTab("Food", true, {})
                    AppServiceTab("Instamart", false, {})
                }
            }
            AppSectionHeader("What's on your mind?", Modifier.padding(horizontal = 16.dp), action = "See all")
            Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AppCuisineCircle("Biryani", {})
                AppCuisineCircle("Pizza", {}, selected = true)
            }
            AppTopAppBar("Cart", {}, subtitle = "30-35 mins to Home", actionIcon = AppIcons.Share)
            Box(Modifier.background(Color.Transparent))
        }
    }
}
