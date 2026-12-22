package com.swiggyclone.feature.home.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.swiggyclone.core.designsystem.components.AppBottomNav
import com.swiggyclone.core.designsystem.components.AppCuisineCircle
import com.swiggyclone.core.designsystem.components.AppLocationHeader
import com.swiggyclone.core.designsystem.components.AppRestaurantCard
import com.swiggyclone.core.designsystem.components.AppRestaurantTile
import com.swiggyclone.core.designsystem.components.AppSearchBar
import com.swiggyclone.core.designsystem.components.AppSectionHeader
import com.swiggyclone.core.designsystem.components.AppServiceTab
import com.swiggyclone.core.designsystem.components.AppTagType
import com.swiggyclone.core.designsystem.gradient.headerBackground
import com.swiggyclone.core.designsystem.theme.AppTheme

/**
 * Placeholder Home (Figma "31 · Home & discovery"): purple header with location + service tabs,
 * search, a cuisine rail, a restaurant-tile rail, a restaurant card and the bottom nav. Static sample
 * data only; the real screen comes with the home feature's domain/data layers.
 */
@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val c = AppTheme.colors
    var tab by remember { mutableIntStateOf(0) }
    var cuisine by remember { mutableIntStateOf(-1) }
    var nav by remember { mutableStateOf("swiggy") }
    Column(modifier.fillMaxSize().background(c.bgDefault).testTag("home")) {
        LazyColumn(Modifier.weight(1f)) {
            item {
                Column(Modifier.fillMaxWidth().headerBackground().statusBarsPadding()) {
                    AppLocationHeader("Home", "HSR Layout, Sector 2, Bengaluru", {}, {}, onDark = true, testTag = "home_location")
                    Box(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                        AppSearchBar("Search for 'Biryani'", {}, testTag = "home_search")
                    }
                    Row(Modifier.padding(horizontal = 16.dp).padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Food", "Instamart", "Dineout", "Scenes").forEachIndexed { i, l ->
                            AppServiceTab(l, tab == i, { tab = i }, testTag = "home_tab_$i")
                        }
                    }
                }
            }
            item {
                AppSectionHeader("What's on your mind?", Modifier.padding(start = 16.dp, end = 16.dp, top = 20.dp, bottom = 12.dp), action = "See all")
                Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    listOf("Biryani", "Pizza", "Burger", "Rolls", "Cakes").forEachIndexed { i, l ->
                        AppCuisineCircle(l, { cuisine = i }, selected = cuisine == i, testTag = "home_cuisine_$i")
                    }
                }
            }
            item {
                AppSectionHeader("Top picks for you", Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 12.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    AppRestaurantTile("Nothing But Chicken", "4.3 • 25 mins", {}, offerLine1 = "Items", offerLine2 = "at ₹118", one = true, testTag = "home_tile_0")
                    AppRestaurantTile("Leon's Burgers", "4.2 • 30 mins", {}, offerLine1 = "Flat", offerLine2 = "₹100 off", testTag = "home_tile_1")
                    AppRestaurantTile("Truffles", "4.5 • 35 mins", {}, offerLine1 = "Upto", offerLine2 = "40% off", testTag = "home_tile_2")
                }
            }
            item {
                AppSectionHeader("Restaurants near you", Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 12.dp))
                AppRestaurantCard(
                    "Meghana Foods", "4.4 (10K+)", "30-35 mins", "Biryani, Andhra, South Indian, Chinese", "HSR Layout • 2.4 km", {},
                    Modifier.padding(horizontal = 16.dp, vertical = 8.dp), offer = "50% off upto ₹100", tag = AppTagType.FreeDelivery,
                    testTag = "home_restaurant_0",
                )
            }
        }
        AppBottomNav(nav, { nav = it }, testTag = "home_bottom_nav")
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun HomeScreenPreview() {
    AppTheme(darkTheme = false) { HomeScreen() }
}
