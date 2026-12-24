package com.swiggyclone.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.swiggyclone.feature.auth.api.SplashRoute
import com.swiggyclone.feature.auth.ui.navigation.authGraph
import com.swiggyclone.feature.home.api.HomeRoute
import com.swiggyclone.feature.home.ui.navigation.homeScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = SplashRoute) {
        authGraph(
            navController = navController,
            onSignedIn = { navController.navigate(HomeRoute) { popUpTo(navController.graph.id) { inclusive = true } } },
        )
        homeScreen()
    }
}
