package com.swiggyclone

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.swiggyclone.navigation.AppNavHost
import com.swiggyclone.navigation.AppViewModel

/** Root composable: owns the NavController and reacts to the session ending (401 / refresh failure). */
@Composable
fun App(viewModel: AppViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val context = LocalContext.current
    LaunchedEffect(viewModel) {
        viewModel.sessionEnded.collect {
            Toast.makeText(context, "Your session has ended. Log in again.", Toast.LENGTH_LONG).show()
        }
    }
    AppNavHost(navController)
}
