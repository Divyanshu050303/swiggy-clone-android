package com.swiggyclone.feature.home.ui.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.swiggyclone.feature.home.api.HomeRoute
import com.swiggyclone.feature.home.ui.screen.HomeScreen

/** Registers [HomeRoute] in the app NavHost. */
fun NavGraphBuilder.homeScreen() {
    composable<HomeRoute> { HomeScreen() }
}
