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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.elevation.AppShadows
import com.swiggyclone.core.designsystem.elevation.appShadow
import com.swiggyclone.core.designsystem.gradient.AppGradients
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles

/**
 * Figma `Restaurant card / Large` (5:86): 200 dp media (radius 16) with a bottom scrim, offer text
 * (Offer/Large) and a heart; then name (Title/Large), rating badge + "4.4 (10K+) • 30-35 mins"
 * (Title/Small), cuisines and area (Body/Medium, `text/secondary`), and an optional tag.
 */
@Composable
fun AppRestaurantCard(
    name: String,
    rating: String,
    meta: String,
    cuisines: String,
    area: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    offer: String? = null,
    tag: AppTagType? = null,
    imageUrl: String? = null,
    favourite: Boolean = false,
    onFavourite: () -> Unit = {},
    testTag: String = "restaurant_card",
) {
    val c = AppTheme.colors
    Column(modifier.testTag(testTag).fillMaxWidth().fadeClickable(pressedAlpha = 0.9f, onClick = onClick), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(Modifier.fillMaxWidth().height(200.dp).clip(AppShape.lg)) {
            DsImage(imageUrl, Modifier.matchParentSize())
            Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(90.dp).background(AppGradients.cardScrim))
            if (offer != null) DsText(offer, AppTextStyles.offerLarge, c.textOnDark, Modifier.align(Alignment.BottomStart).padding(12.dp), maxLines = 1)
            DsIcon(
                AppIcons.Heart, 24.dp, if (favourite) c.brandPrimary else c.textOnDark,
                Modifier.align(Alignment.TopEnd).padding(12.dp).fadeClickable(onClick = onFavourite).testTag("$testTag.favourite"),
            )
        }
        Column(Modifier.padding(horizontal = 4.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            DsText(name, AppTextStyles.titleLarge, c.textPrimary, maxLines = 1)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                AppRatingBadge()
                DsText("$rating • $meta", AppTextStyles.titleSmall, c.textPrimary, maxLines = 1)
            }
            DsText(cuisines, AppTextStyles.bodyMedium, c.textSecondary, maxLines = 1)
            DsText(area, AppTextStyles.bodyMedium, c.textSecondary, maxLines = 1)
            if (tag != null) AppTag(tag, Modifier.padding(top = 4.dp))
        }
    }
}

/**
 * Figma `Restaurant tile` (20:181): 104 dp square media (radius 16) with scrim, One badge, heart,
 * two-line offer (Overline + Offer/Small); name (Label/Medium) and "★ 4.3 • 25 mins" (Caption).
 */
@Composable
fun AppRestaurantTile(
    name: String,
    meta: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    offerLine1: String? = null,
    offerLine2: String? = null,
    one: Boolean = false,
    imageUrl: String? = null,
    testTag: String = "restaurant_tile",
) {
    val c = AppTheme.colors
    Column(modifier.testTag(testTag).width(104.dp).fadeClickable(onClick = onClick), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Box(Modifier.size(104.dp).clip(AppShape.lg)) {
            DsImage(imageUrl, Modifier.matchParentSize())
            Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(52.dp).background(AppGradients.tileScrim))
            if (one) AppOneBadge(Modifier.align(Alignment.TopStart).padding(6.dp))
            DsIcon(AppIcons.Heart, 18.dp, c.textOnDark, Modifier.align(Alignment.TopEnd).padding(6.dp))
            Column(Modifier.align(Alignment.BottomStart).padding(8.dp)) {
                offerLine1?.let { DsText(it, AppTextStyles.overline, c.textOnDark, maxLines = 1) }
                offerLine2?.let { DsText(it, AppTextStyles.offerSmall, c.textOnDark, maxLines = 1) }
            }
        }
        DsText(name, AppTextStyles.labelMedium, c.textPrimary, maxLines = 1)
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            DsIcon(AppIcons.Star, 12.dp, c.foodRating)
            DsText(meta, AppTextStyles.caption, c.textSecondary, maxLines = 1)
        }
    }
}

/**
 * Figma `Dish card` (20:197): 112 dp image (radius 14) with a 28 dp add button, veg mark + 2-line name,
 * price (Title/Small) + struck-through old price (Caption), green rating chip, restaurant (Caption).
 */
@Composable
fun AppDishCard(
    name: String,
    price: String,
    restaurant: String,
    onClick: () -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier,
    veg: Boolean = true,
    oldPrice: String? = null,
    rating: String? = null,
    imageUrl: String? = null,
    testTag: String = "dish_card",
) {
    val c = AppTheme.colors
    Column(modifier.testTag(testTag).width(112.dp).fadeClickable(onClick = onClick), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(Modifier.size(112.dp)) {
            DsImage(imageUrl, Modifier.matchParentSize(), RoundedCornerShape(14.dp))
            Box(
                Modifier.align(Alignment.BottomEnd).padding(6.dp).size(28.dp).background(c.bgDefault, AppShape.sm)
                    .border(1.dp, c.borderDefault, AppShape.sm).fadeClickable(onClick = onAdd).testTag("$testTag.add"),
                contentAlignment = Alignment.Center,
            ) { DsIcon(AppIcons.Plus, 18.dp, c.foodAdd) }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            AppVegMark(veg, Modifier.padding(top = 2.dp), size = 12.dp)
            DsText(name, AppTextStyles.labelMedium, c.textPrimary, maxLines = 2)
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            DsText(price, AppTextStyles.titleSmall, c.textPrimary)
            if (oldPrice != null) androidx.compose.material3.Text(oldPrice, style = AppTextStyles.caption.copy(textDecoration = TextDecoration.LineThrough), color = c.textTertiary)
        }
        if (rating != null) Row(
            Modifier.background(c.statusSuccessSubtle, RoundedCornerShape(6.dp)).padding(start = 4.dp, end = 6.dp, top = 1.dp, bottom = 1.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            DsIcon(AppIcons.Star, 11.dp, c.statusSuccess)
            DsText(rating, AppTextStyles.caption, c.statusSuccess)
        }
        DsText(restaurant, AppTextStyles.caption, c.textTertiary, maxLines = 1)
    }
}

/**
 * Figma `Food item card` (5:189), State Default / Added / Out of stock: menu row with veg mark +
 * optional Bestseller tag, name (Title/Medium), price, rating, description (Body/Small) on the left and a
 * 140 dp image with an overlapping [AppAddButton] and "Customisable" caption on the right.
 */
@Composable
fun AppFoodItemCard(
    name: String,
    price: String,
    description: String,
    addState: AppAddButtonState,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier,
    veg: Boolean = true,
    bestseller: Boolean = false,
    rating: String? = null,
    quantity: Int = 1,
    onIncrement: () -> Unit = onAdd,
    onDecrement: () -> Unit = {},
    customisable: Boolean = false,
    imageUrl: String? = null,
    testTag: String = "food_item",
) {
    val c = AppTheme.colors
    val outOfStock = addState == AppAddButtonState.SoldOut
    Row(modifier.testTag(testTag).fillMaxWidth().background(c.bgDefault).padding(top = 20.dp, bottom = 24.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Column(Modifier.weight(1f).alpha(if (outOfStock) 0.6f else 1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                AppVegMark(veg)
                if (bestseller) AppTag(AppTagType.Bestseller)
            }
            DsText(name, AppTextStyles.titleMedium, c.textPrimary, maxLines = 2)
            DsText(price, AppTextStyles.titleSmall, c.textPrimary)
            if (rating != null) Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                DsIcon(AppIcons.Star, 14.dp, c.statusSuccess)
                DsText(rating, AppTextStyles.labelMedium, c.statusSuccess)
            }
            DsText(description, AppTextStyles.bodySmall, c.textSecondary, maxLines = 2)
        }
        Column(Modifier.width(140.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(140.dp, 160.dp)) {
                DsImage(imageUrl, Modifier.size(140.dp).alpha(if (outOfStock) 0.5f else 1f), AppShape.lg)
                AppAddButton(addState, onAdd, Modifier.align(Alignment.BottomCenter), quantity, onIncrement, onDecrement, "$testTag.add")
            }
            if (customisable) DsText("Customisable", AppTextStyles.caption, c.textTertiary, Modifier.padding(top = 4.dp))
        }
    }
}

/**
 * Figma `Offer card` (5:77): 58 dp, radius 16, `border/default`; 36 dp `brand/subtle` badge with a percent
 * icon, title (Title/Small) and code line (Overline, `text/tertiary`).
 */
@Composable
fun AppOfferCard(title: String, code: String, modifier: Modifier = Modifier, onClick: () -> Unit = {}, testTag: String = "offer_card") {
    val c = AppTheme.colors
    Row(
        modifier.testTag(testTag).height(58.dp).background(c.bgDefault, AppShape.lg).border(1.dp, c.borderDefault, AppShape.lg)
            .fadeClickable(onClick = onClick).padding(start = 12.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(Modifier.size(36.dp).background(c.brandSubtle, CircleShape), contentAlignment = Alignment.Center) { DsIcon(AppIcons.Percent, 20.dp, c.brandPrimary) }
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            DsText(title, AppTextStyles.titleSmall, c.textPrimary, maxLines = 1)
            DsText(code, AppTextStyles.overline, c.textTertiary, maxLines = 1)
        }
    }
}

/**
 * Figma `Service tile` (5:72): 160 × 168, radius 20, Elevation/Card; title (Title/Small), subtitle
 * (Overline), offer (Offer/Small, `text/brand`) and a 96 dp round artwork bottom-right.
 */
@Composable
fun AppServiceTile(title: String, subtitle: String, offer: String, onClick: () -> Unit, modifier: Modifier = Modifier, imageUrl: String? = null, testTag: String = "service_tile") {
    val c = AppTheme.colors
    Box(
        modifier.testTag(testTag).size(160.dp, 168.dp).appShadow(AppShadows.card, AppShape.xl).background(c.bgDefault, AppShape.xl)
            .clip(AppShape.xl).fadeClickable(onClick = onClick).padding(14.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            DsText(title, AppTextStyles.titleSmall, c.textPrimary, maxLines = 1)
            DsText(subtitle, AppTextStyles.overline, c.textTertiary, maxLines = 1)
            DsText(offer, AppTextStyles.offerSmall, c.textBrand, maxLines = 1)
        }
        DsImage(imageUrl, Modifier.align(Alignment.BottomEnd).padding(end = 0.dp).size(80.dp), CircleShape)
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 1100)
@Composable
private fun AppCardsPreview() {
    AppTheme(darkTheme = false) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            AppRestaurantCard("Meghana Foods", "4.4 (10K+)", "30-35 mins", "Biryani, Andhra, South Indian", "HSR Layout • 2.4 km", {}, offer = "50% off upto ₹100", tag = AppTagType.FreeDelivery)
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AppRestaurantTile("Nothing But Chicken", "4.3 • 25 mins", {}, offerLine1 = "Items", offerLine2 = "at ₹118", one = true)
                AppDishCard("Cheese Veg-Zinger Burger", "₹180", "FreshMenu", {}, {}, oldPrice = "₹213", rating = "3.8 (9)")
                AppServiceTile("Food delivery", "From restaurants", "Upto 60% off", {})
            }
            AppFoodItemCard("Paneer Butter Masala", "₹289", "Soft paneer cubes simmered in a rich, buttery tomato gravy.", AppAddButtonState.Add, {}, bestseller = true, rating = "4.5 (120)", customisable = true)
            AppOfferCard("Flat ₹125 off", "Use AXIS125 | above ₹499")
        }
    }
}
