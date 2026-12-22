package com.swiggyclone.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.swiggyclone.feature.home.api.HomeRoute
import com.swiggyclone.feature.home.ui.navigation.homeScreen

/** App-level NavHost. Each feature registers its graph here (see README "How to add a feature"). */
@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = HomeRoute) {
        homeScreen()
    }
}
