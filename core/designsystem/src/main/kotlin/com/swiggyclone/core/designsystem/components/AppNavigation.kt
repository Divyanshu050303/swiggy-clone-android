package com.swiggyclone.core.designsystem.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.R
import com.swiggyclone.core.designsystem.elevation.AppShadows
import com.swiggyclone.core.designsystem.elevation.appShadow
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

data class AppBottomNavItem(val key: String, @StringRes val label: Int, @DrawableRes val icon: Int)

val DefaultBottomNavItems: List<AppBottomNavItem> = listOf(
    AppBottomNavItem("swiggy", R.string.ds_nav_swiggy, AppIcons.Home),
    AppBottomNavItem("food", R.string.ds_nav_food, AppIcons.Food),
    AppBottomNavItem("instamart", R.string.ds_nav_instamart, AppIcons.Bag),
    AppBottomNavItem("dineout", R.string.ds_nav_dineout, AppIcons.Dineout),
    AppBottomNavItem("scenes", R.string.ds_nav_scenes, AppIcons.Ticket),
)

@Composable
fun AppBottomNav(
    selectedKey: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    items: List<AppBottomNavItem> = DefaultBottomNavItems,
    testTag: String = "bottom_nav",
) {
    val c = AppTheme.colors
    Box(
        modifier.testTag(testTag).fillMaxWidth().background(c.bgDefault)
            .drawBehind { drawLine(c.borderDefault, Offset.Zero, Offset(size.width, 0f), 1.dp.toPx()) }
            .navigationBarsPadding(),
    ) {
        Row(Modifier.fillMaxWidth().heightIn(min = 64.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            items.forEach { item ->
                val active = item.key == selectedKey
                val tint = if (active) c.textBrand else c.textSecondary
                Column(
                    Modifier.weight(1f).fadeClickable { onSelect(item.key) }.testTag("$testTag.${item.key}"),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Box(Modifier.size(28.dp, 3.dp).background(if (active) c.brandPrimary else androidx.compose.ui.graphics.Color.Transparent, RoundedCornerShape(2.dp)))
                    DsIcon(item.icon, 24.dp, tint)
                    DsText(stringResource(item.label), AppTextStyles.labelMedium, tint, maxLines = 1)
                }
            }
        }
    }
}

@Composable
fun AppCartBar(itemCount: Int, onClick: () -> Unit, modifier: Modifier = Modifier, testTag: String = "cart_bar") {
    val c = AppTheme.colors
    Row(
        modifier.testTag(testTag).fillMaxWidth().heightIn(min = 52.dp).appShadow(AppShadows.floating, AppShape.md)
            .background(c.statusSuccess, AppShape.md).fadeClickable(pressedAlpha = 0.9f, onClick = onClick).padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        DsText(pluralStringResource(R.plurals.ds_cart_items_added, itemCount, itemCount), AppTextStyles.labelLarge, c.textOnDark, Modifier.weight(1f))
        DsText(stringResource(R.string.ds_view_cart), AppTextStyles.labelLarge, c.textOnDark)
        DsIcon(AppIcons.Bag, 20.dp, c.textOnDark)
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun AppNavigationPreview() {
    AppTheme(darkTheme = false) {
        Column {
            AppCartBar(2, {}, Modifier.padding(16.dp))
            Spacer(Modifier.height(16.dp))
            AppBottomNav("swiggy", {})
        }
    }
}
