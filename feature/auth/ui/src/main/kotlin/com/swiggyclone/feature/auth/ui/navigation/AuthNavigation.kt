package com.swiggyclone.feature.auth.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.swiggyclone.feature.auth.api.LocationAccessRoute
import com.swiggyclone.feature.auth.api.LoginRoute
import com.swiggyclone.feature.auth.api.OtpRoute
import com.swiggyclone.feature.auth.api.SplashRoute
import com.swiggyclone.feature.auth.api.domain.model.LaunchDestination
import com.swiggyclone.feature.auth.ui.screen.LocationAccessScreen
import com.swiggyclone.feature.auth.ui.screen.LoginScreen
import com.swiggyclone.feature.auth.ui.screen.OtpScreen
import com.swiggyclone.feature.auth.ui.screen.SplashScreen

fun NavGraphBuilder.authGraph(
    navController: NavController,
    onSignedIn: () -> Unit,
) {
    composable<SplashRoute> {
        SplashScreen(onFinished = { destination ->
            when (destination) {
                LaunchDestination.Home -> onSignedIn()
                LaunchDestination.LocationAccess -> navController.navigate(LocationAccessRoute) {
                    popUpTo<SplashRoute> { inclusive = true }
                }
                LaunchDestination.Login -> navController.navigate(LoginRoute) {
                    popUpTo<SplashRoute> { inclusive = true }
                }
            }
        })
    }
    composable<LocationAccessRoute> {
        LocationAccessScreen(onDone = {
            navController.navigate(LoginRoute) { popUpTo<LocationAccessRoute> { inclusive = true } }
        })
    }
    composable<LoginRoute> {
        LoginScreen(onOtpSent = { phone -> navController.navigate(OtpRoute(phone)) { launchSingleTop = true } })
    }
    composable<OtpRoute> {
        OtpScreen(onBack = { navController.popBackStack() }, onVerified = onSignedIn)
    }
}
