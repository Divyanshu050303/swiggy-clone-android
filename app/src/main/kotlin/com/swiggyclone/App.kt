package com.swiggyclone

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.swiggyclone.feature.auth.api.LoginRoute
import com.swiggyclone.navigation.AppNavHost
import com.swiggyclone.navigation.AppViewModel

@Composable
fun App(viewModel: AppViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val context = LocalContext.current
    LaunchedEffect(viewModel) {
        viewModel.sessionEnded.collect {
            Toast.makeText(context, "Your session has ended. Log in again.", Toast.LENGTH_LONG).show()
            navController.navigate(LoginRoute) { popUpTo(navController.graph.id) { inclusive = true } }
        }
    }
    AppNavHost(navController)
}
