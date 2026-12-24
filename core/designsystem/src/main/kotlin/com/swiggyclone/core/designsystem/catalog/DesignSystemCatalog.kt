package com.swiggyclone.core.designsystem.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.color.AppPalette
import com.swiggyclone.core.designsystem.color.tokens
import com.swiggyclone.core.designsystem.components.AppAddButton
import com.swiggyclone.core.designsystem.components.AppAddButtonState
import com.swiggyclone.core.designsystem.components.AppBillRow
import com.swiggyclone.core.designsystem.components.AppBillRowKind
import com.swiggyclone.core.designsystem.components.AppBottomNav
import com.swiggyclone.core.designsystem.components.AppBottomSheet
import com.swiggyclone.core.designsystem.components.AppButton
import com.swiggyclone.core.designsystem.components.AppButtonSize
import com.swiggyclone.core.designsystem.components.AppButtonType
import com.swiggyclone.core.designsystem.components.AppCartBar
import com.swiggyclone.core.designsystem.components.AppChip
import com.swiggyclone.core.designsystem.components.AppChipKind
import com.swiggyclone.core.designsystem.components.AppCuisineCircle
import com.swiggyclone.core.designsystem.components.AppDialog
import com.swiggyclone.core.designsystem.components.AppDishCard
import com.swiggyclone.core.designsystem.components.AppEmptyKind
import com.swiggyclone.core.designsystem.components.AppEmptyState
import com.swiggyclone.core.designsystem.components.AppFoodItemCard
import com.swiggyclone.core.designsystem.components.AppListRow
import com.swiggyclone.core.designsystem.components.AppLocationHeader
import com.swiggyclone.core.designsystem.components.AppOfferCard
import com.swiggyclone.core.designsystem.components.AppOneBadge
import com.swiggyclone.core.designsystem.components.AppOptionRow
import com.swiggyclone.core.designsystem.components.AppPaymentMethodRow
import com.swiggyclone.core.designsystem.components.AppPaymentState
import com.swiggyclone.core.designsystem.components.AppQuantityStepper
import com.swiggyclone.core.designsystem.components.AppRatingBadge
import com.swiggyclone.core.designsystem.components.AppRestaurantCard
import com.swiggyclone.core.designsystem.components.AppRestaurantCardSkeleton
import com.swiggyclone.core.designsystem.components.AppRestaurantTile
import com.swiggyclone.core.designsystem.components.AppOtpInput
import com.swiggyclone.core.designsystem.components.AppSearchBar
import com.swiggyclone.core.designsystem.components.AppSectionHeader
import com.swiggyclone.core.designsystem.components.AppSegmentedToggle
import com.swiggyclone.core.designsystem.components.AppSelectionControl
import com.swiggyclone.core.designsystem.components.AppServiceTab
import com.swiggyclone.core.designsystem.components.AppServiceTile
import com.swiggyclone.core.designsystem.components.AppSnackbar
import com.swiggyclone.core.designsystem.components.AppSnackbarTone
import com.swiggyclone.core.designsystem.components.AppSpinner
import com.swiggyclone.core.designsystem.components.AppStepperSize
import com.swiggyclone.core.designsystem.components.AppTag
import com.swiggyclone.core.designsystem.components.AppTagType
import com.swiggyclone.core.designsystem.components.AppTextField
import com.swiggyclone.core.designsystem.components.AppTopAppBar
import com.swiggyclone.core.designsystem.components.AppTrackingStatusCard
import com.swiggyclone.core.designsystem.components.AppTrackingStep
import com.swiggyclone.core.designsystem.components.AppTrackingStepState
import com.swiggyclone.core.designsystem.components.AppVegMark
import com.swiggyclone.core.designsystem.components.AppVegToggle
import com.swiggyclone.core.designsystem.elevation.AppShadows
import com.swiggyclone.core.designsystem.elevation.appShadow
import com.swiggyclone.core.designsystem.gradient.AppGradients
import com.swiggyclone.core.designsystem.gradient.headerBackground
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.shapes.AppRadius
import com.swiggyclone.core.designsystem.shapes.AppShape
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.designsystem.typography.AppTextStyles
import com.swiggyclone.core.designsystem.typography.casedFor

@Composable
fun DesignSystemCatalog(modifier: Modifier = Modifier) {
    val system = isSystemInDarkTheme()
    var dark by remember { mutableStateOf(system) }
    AppTheme(darkTheme = dark) {
        val c = AppTheme.colors
        LazyColumn(modifier.fillMaxSize().background(c.bgSubtle).testTag("catalog")) {
            item {
                Row(
                    Modifier.fillMaxWidth().headerBackground().statusBarsPadding().padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Swiggy design system", style = AppTextStyles.headlineMedium, color = c.textOnDark)
                        Text("core/designsystem · Figma zD85CjKk…", style = AppTextStyles.bodySmall, color = c.headerTextMuted)
                    }
                    Text(if (dark) "Dark" else "Light", style = AppTextStyles.labelMedium, color = c.textOnDark, modifier = Modifier.padding(end = 8.dp))
                    Switch(dark, { dark = it }, Modifier.testTag("catalog.dark_toggle"))
                }
            }
            item { Section("Semantic colors") { SemanticColors() } }
            item { Section("Primitives") { Primitives() } }
            item { Section("Typography") { Typography() } }
            item { Section("Spacing & radius") { SpacingRadius() } }
            item { Section("Shadows & gradients") { ShadowsGradients() } }
            item { Section("Icons") { Icons() } }
            item { Section("Buttons") { Buttons() } }
            item { Section("Food controls") { FoodControls() } }
            item { Section("Chips & tags") { ChipsTags() } }
            item { Section("Inputs & headers") { InputsHeaders() } }
            item { Section("Cards") { Cards() } }
            item { Section("Rows") { Rows() } }
            item { Section("Tracking") { Tracking() } }
            item { Section("Feedback") { Feedback() } }
            item { Section("Navigation") { Navigation() } }
            item { Spacer(Modifier.navigationBarsPadding().height(48.dp)) }
        }
    }
}

@Composable
private fun Section(title: String, content: @Composable ColumnScope.() -> Unit) {
    val c = AppTheme.colors
    Column(
        Modifier.fillMaxWidth().padding(top = 12.dp).background(c.bgDefault).padding(16.dp)
            .testTag("catalog.${title.lowercase().replace(Regex("[^a-z]+"), "_")}"),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(title.uppercase(), style = AppTextStyles.overline, color = c.textTertiary)
        content()
    }
}

private fun Color.hex(): String = "#" + Integer.toHexString(toArgb()).uppercase().padStart(8, '0').let { if (it.startsWith("FF")) it.drop(2) else it }

@Composable
private fun Swatch(name: String, color: Color, width: Int = 104) {
    val c = AppTheme.colors
    Column(Modifier.width(width.dp)) {
        Box(Modifier.fillMaxWidth().height(36.dp).background(color, AppShape.sm).border(1.dp, c.borderDefault, AppShape.sm))
        Text(name, style = AppTextStyles.labelMedium, color = c.textPrimary, maxLines = 1)
        Text(color.hex(), style = AppTextStyles.caption, color = c.textSecondary)
    }
}

@Composable
private fun SemanticColors() {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AppTheme.colors.tokens().forEach { (n, col) -> Swatch(n, col) }
    }
}

@Composable
private fun Primitives() {
    AppPalette.scales.forEach { (scale, steps) ->
        Text(scale, style = AppTextStyles.titleSmall, color = AppTheme.colors.textPrimary)
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            steps.forEach { (s, col) -> Swatch(s, col, 64) }
        }
    }
}

@Composable
private fun Typography() {
    val c = AppTheme.colors
    AppTextStyles.all.forEach { (name, style) ->
        Column {
            Text("Swiggy it, eat it".casedFor(style), style = style, color = c.textPrimary)
            Text("$name · ${style.fontSize.value.toInt()}/${style.lineHeight.value.toInt()} · ${style.fontWeight?.weight}", style = AppTextStyles.caption, color = c.textTertiary)
        }
    }
}

@Composable
private fun SpacingRadius() {
    val c = AppTheme.colors
    AppTheme.spacing.all.forEach { (n, d) ->
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(n, style = AppTextStyles.caption, color = c.textSecondary, modifier = Modifier.width(80.dp))
            Box(Modifier.size(d, 12.dp).background(c.brandPrimary))
        }
    }
    FlowRow(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AppRadius.all.forEach { (n, r) ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(56.dp).background(c.brandSubtle, RoundedCornerShape(r)).border(1.5.dp, c.borderBrand, RoundedCornerShape(r)))
                Text("$n ${r.value.toInt()}", style = AppTextStyles.caption, color = c.textSecondary)
            }
        }
    }
}

@Composable
private fun ShadowsGradients() {
    val c = AppTheme.colors
    FlowRow(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        AppShadows.all.forEach { (n, s) ->
            Box(Modifier.size(88.dp, 64.dp).appShadow(s, AppShape.md).background(c.bgRaised, AppShape.md), contentAlignment = Alignment.Center) {
                Text(n, style = AppTextStyles.labelMedium, color = c.textPrimary)
            }
        }
    }
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AppGradients.all.forEach { (n, b) ->
            Column { Box(Modifier.size(104.dp, 56.dp).background(c.textTertiary, AppShape.sm).background(b, AppShape.sm)); Text(n, style = AppTextStyles.caption, color = c.textSecondary) }
        }
    }
}

@Composable
private fun Icons() {
    val c = AppTheme.colors
    FlowRow(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AppIcons.all.forEach { (n, id) ->
            Column(Modifier.width(60.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(painterResource(id), n, Modifier.size(24.dp), tint = c.textPrimary)
                Text(n, style = AppTextStyles.caption, color = c.textSecondary, maxLines = 1)
            }
        }
    }
}

@Composable
private fun Buttons() {
    AppButtonType.entries.forEach { t ->
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            AppButton(t.name, {}, Modifier.weight(1f), type = t, testTag = "catalog.button.${t.name}")
            AppButton("Small", {}, type = t, size = AppButtonSize.Small, fullWidth = false)
        }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        AppButton("Disabled", {}, Modifier.weight(1f), enabled = false)
        AppButton("Loading", {}, Modifier.weight(1f), loading = true)
    }
}

@Composable
private fun FoodControls() {
    var qty by remember { mutableIntStateOf(1) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        AppAddButton(AppAddButtonState.Add, { qty = 1 })
        AppAddButton(AppAddButtonState.Added, {}, quantity = qty, onIncrement = { qty++ }, onDecrement = { if (qty > 1) qty-- })
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        AppAddButton(AppAddButtonState.SoldOut, {})
        AppQuantityStepper(qty, { qty++ }, { if (qty > 1) qty-- })
        AppQuantityStepper(qty, { qty++ }, { if (qty > 1) qty-- }, size = AppStepperSize.Small)
    }
    var veg by remember { mutableStateOf(true) }
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
        AppVegMark(true); AppVegMark(false); AppRatingBadge(); AppRatingBadge(rating = "4.4"); AppOneBadge()
        AppVegToggle(veg, { veg = it })
        AppSelectionControl(true); AppSelectionControl(false); AppSelectionControl(true, radio = false); AppSelectionControl(false, radio = false)
    }
    AppSpinner()
}

@Composable
private fun ChipsTags() {
    var sel by remember { mutableStateOf(true) }
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AppChip("Ratings 4.0+", sel, { sel = !sel })
        AppChip("Filter", false, {}, kind = AppChipKind.LeadingIcon)
        AppChip("Sort by", true, {}, kind = AppChipKind.Dropdown)
    }
    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) { AppTagType.entries.forEach { AppTag(it) } }
    var seg by remember { mutableIntStateOf(0) }
    AppSegmentedToggle(listOf("Min Rs. 100 off", "Fast delivery"), seg, { seg = it })
}

@Composable
private fun InputsHeaders() {
    var text by remember { mutableStateOf("") }
    AppSearchBar("Search for 'Biryani'", {})
    AppTextField("House / Flat / Floor No.", text, { text = it }, placeholder = "Enter details")
    AppTextField("House / Flat / Floor No.", "Flat 402", {}, error = "Please enter your flat / house number")
    AppTextField("House / Flat / Floor No.", "Not editable", {}, enabled = false)
    var otp by remember { mutableStateOf("") }
    AppOtpInput(otp, { otp = it }, autoFocus = false, testTag = "catalog_otp")
    AppOtpInput("482019", {}, isError = true, autoFocus = false, testTag = "catalog_otp_error")
    AppLocationHeader("Home", "HSR Layout, Sector 2, Bengaluru, Karnataka", {}, {})
    Column(Modifier.fillMaxWidth().headerBackground(AppShape.lg)) {
        AppLocationHeader("Home", "HSR Layout, Sector 2, Bengaluru", {}, {}, onDark = true)
        var tab by remember { mutableIntStateOf(0) }
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Food", "Instamart", "Dineout", "Scenes").forEachIndexed { i, l -> AppServiceTab(l, tab == i, { tab = i }) }
        }
    }
    AppSectionHeader("What's on your mind?", action = "See all")
    var cuisine by remember { mutableIntStateOf(1) }
    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        listOf("Biryani", "Pizza", "Burger", "Rolls").forEachIndexed { i, l -> AppCuisineCircle(l, { cuisine = i }, selected = cuisine == i) }
    }
    AppTopAppBar("Cart", {}, subtitle = "30-35 mins to Home", actionIcon = AppIcons.Share)
}

@Composable
private fun Cards() {
    AppRestaurantCard("Meghana Foods", "4.4 (10K+)", "30-35 mins", "Biryani, Andhra, South Indian, Chinese", "HSR Layout • 2.4 km", {}, offer = "50% off upto ₹100", tag = AppTagType.FreeDelivery)
    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        AppRestaurantTile("Nothing But Chicken", "4.3 • 25 mins", {}, offerLine1 = "Items", offerLine2 = "at ₹118", one = true)
        AppRestaurantTile("Leon's Burgers", "4.2 • 30 mins", {}, offerLine1 = "Flat", offerLine2 = "₹100 off")
        AppDishCard("Cheese Veg-Zinger Burger", "₹180", "FreshMenu", {}, {}, oldPrice = "₹213", rating = "3.8 (9)")
        AppDishCard("Chicken Biryani", "₹320", "Meghana Foods", {}, {}, veg = false, rating = "4.6 (2K)")
    }
    Row(Modifier.horizontalScroll(rememberScrollState()).padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        AppServiceTile("Food delivery", "From restaurants", "Upto 60% off", {})
        AppOfferCard("Flat ₹125 off", "Use AXIS125 | above ₹499")
    }
    AppFoodItemCard("Paneer Butter Masala", "₹289", "Soft paneer cubes simmered in a rich, buttery tomato gravy.", AppAddButtonState.Add, {}, bestseller = true, rating = "4.5 (120)", customisable = true)
    AppFoodItemCard("Butter Naan", "₹59", "Soft leavened bread finished with butter.", AppAddButtonState.Added, {}, quantity = 2)
    AppFoodItemCard("Chicken 65", "₹249", "Spicy, deep-fried chicken bites.", AppAddButtonState.SoldOut, {}, veg = false)
}

@Composable
private fun Rows() {
    AppListRow("Apply Coupon", AppIcons.Offer, {}, subtitle = "Save ₹125 with AXIS125")
    Column {
        AppBillRow("Item Total", "₹578")
        AppBillRow("Delivery Fee | 2.4 kms", "FREE", kind = AppBillRowKind.Strike, was = "₹38")
        AppBillRow("To Pay", "₹612", kind = AppBillRowKind.Total)
    }
    var opt by remember { mutableIntStateOf(0) }
    Column {
        AppOptionRow("Full (serves 2)", opt == 0, { opt = 0 }, price = "₹289")
        AppOptionRow("Half (serves 1)", opt == 1, { opt = 1 }, price = "₹169")
        AppOptionRow("Extra cheese", true, {}, price = "₹40", radio = false)
    }
    var pay by remember { mutableIntStateOf(0) }
    AppPaymentMethodRow("Swiggy UPI", "Pay with UPI PIN — no app switch", AppIcons.Bank, if (pay == 0) AppPaymentState.Selected else AppPaymentState.Default, { pay = 0 })
    AppPaymentMethodRow("Credit / Debit card", "Visa, Mastercard, RuPay", AppIcons.Card, if (pay == 1) AppPaymentState.Selected else AppPaymentState.Default, { pay = 1 })
    AppPaymentMethodRow("Cash on Delivery", "Not available for this order", AppIcons.Cash, AppPaymentState.Unavailable, {})
}

@Composable
private fun Tracking() {
    Box(Modifier.background(AppTheme.colors.bgSubtle, AppShape.xl).padding(8.dp)) {
        AppTrackingStatusCard("On time", "Preparing your order", "Delivery partner is waiting at the restaurant", 15)
    }
    Column {
        AppTrackingStep("Order received", "8:42 PM", AppTrackingStepState.Done)
        AppTrackingStep("Preparing your food", "Meghana Foods is cooking your order", AppTrackingStepState.Current)
        AppTrackingStep("Valet on the way", "Expected 9:05 PM", AppTrackingStepState.Upcoming, last = true)
    }
}

@Composable
private fun Feedback() {
    AppSnackbarTone.entries.forEach { AppSnackbar("${it.name}: Coupon AXIS125 applied", tone = it, action = if (it == AppSnackbarTone.Neutral) "Undo" else null) }
    Box(Modifier.fillMaxWidth().background(AppTheme.colors.overlayScrim, AppShape.md).padding(vertical = 16.dp), contentAlignment = Alignment.Center) {
        AppDialog("Items already in cart", "Your cart contains items from Meghana Foods. Discard them and add from this restaurant?", "Yes, start afresh", {}, dismiss = "No")
    }
    AppBottomSheet("Paneer Butter Masala", {}, subtitle = "Customise as per your taste") {
        AppOptionRow("Full (serves 2)", true, {}, price = "₹289")
    }
    AppRestaurantCardSkeleton()
    AppEmptyState("Your cart is empty", "You can go to home page to view more restaurants", action = "See restaurants near you")
    AppEmptyState("No internet connection", "Please check your internet connection and try again", kind = AppEmptyKind.Offline, action = "Retry")
}

@Composable
private fun Navigation() {
    var tab by remember { mutableStateOf("swiggy") }
    AppCartBar(2, {})
    AppBottomNav(tab, { tab = it })
}

@Preview(showBackground = true, widthDp = 360, heightDp = 4000)
@Composable
private fun DesignSystemCatalogPreview() {
    DesignSystemCatalog()
}
