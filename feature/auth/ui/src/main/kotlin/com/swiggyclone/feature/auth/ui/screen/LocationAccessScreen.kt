package com.swiggyclone.feature.auth.ui.screen

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.swiggyclone.core.designsystem.components.AppButton
import com.swiggyclone.core.designsystem.components.AppButtonType
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.feature.auth.ui.R
import com.swiggyclone.feature.auth.ui.components.StatusBarIcons
import com.swiggyclone.feature.auth.ui.state.AuthCopy
import com.swiggyclone.feature.auth.ui.state.LocationAccessEvent
import com.swiggyclone.feature.auth.ui.state.LocationAccessUiState
import com.swiggyclone.feature.auth.ui.viewmodel.LocationAccessViewModel

@Composable
fun LocationAccessScreen(
    onDone: () -> Unit,
    viewModel: LocationAccessViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val done by rememberUpdatedState(onDone)
    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                LocationAccessEvent.Done -> done()
            }
        }
    }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        viewModel.onPromptHandled()
    }
    LocationAccessContent(
        state = state,
        onAllow = {
            viewModel.onRequestStarted()
            launcher.launch(LocationPermission.all)
        },
        onManual = viewModel::onPromptHandled,
    )
}

@Composable
internal fun LocationAccessContent(
    state: LocationAccessUiState,
    onAllow: () -> Unit,
    onManual: () -> Unit,
) {
    val c = AppTheme.colors
    val type = AppTheme.typography
    StatusBarIcons(dark = true)
    Column(
        Modifier.fillMaxSize().background(c.bgDefault).statusBarsPadding().navigationBarsPadding().testTag("auth_location"),
    ) {
        Column(
            Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.height(136.dp))
            Box(Modifier.size(180.dp).background(c.brandSubtle, CircleShape)) {
                Image(
                    painter = painterResource(R.drawable.feature_auth_ui_location_pin),
                    contentDescription = null,
                    modifier = Modifier.offset(x = 46.dp, y = 40.dp).size(88.dp),
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(
                AuthCopy.Location.TITLE,
                style = type.headlineLarge,
                color = c.textPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(16.dp))
            Text(
                AuthCopy.Location.BODY,
                style = type.bodyMedium,
                color = c.textSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        Column(
            Modifier.padding(start = 16.dp, end = 16.dp, bottom = BottomGap),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AppButton(
                text = AuthCopy.Location.ALLOW,
                onClick = onAllow,
                enabled = !state.requesting,
                testTag = "auth_location_allow",
            )
            AppButton(
                text = AuthCopy.Location.MANUAL,
                onClick = onManual,
                type = AppButtonType.Tertiary,
                enabled = !state.requesting,
                testTag = "auth_location_manual",
            )
        }
    }
}

private val BottomGap = 12.dp

@Preview(widthDp = 360, heightDp = 800)
@Composable
private fun LocationAccessPreview() {
    AppTheme(darkTheme = false) { LocationAccessContent(LocationAccessUiState(), {}, {}) }
}
