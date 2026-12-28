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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.swiggyclone.core.designsystem.components.AppButton
import com.swiggyclone.core.designsystem.components.AppButtonType
import com.swiggyclone.core.designsystem.layout.contentWidth
import com.swiggyclone.core.designsystem.layout.screenHeightFraction
import com.swiggyclone.core.designsystem.preview.AppScreenPreviews
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.feature.auth.ui.R
import com.swiggyclone.feature.auth.ui.components.StatusBarIcons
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
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            Modifier.weight(1f).contentWidth().verticalScroll(rememberScrollState()).padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.height(screenHeightFraction(TopGapFraction, TopGapMin, TopGapMax)))
            val art = screenHeightFraction(ArtFraction, ArtMin, ArtMax)
            Box(Modifier.size(art).background(c.brandSubtle, CircleShape), contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(R.drawable.feature_auth_ui_location_pin),
                    contentDescription = null,
                    modifier = Modifier.offset(y = -art * PinLift).size(art * PinScale),
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(
                stringResource(R.string.auth_location_title),
                style = type.headlineLarge,
                color = c.textPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(16.dp))
            Text(
                stringResource(R.string.auth_location_body),
                style = type.bodyMedium,
                color = c.textSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        Column(
            Modifier.contentWidth().padding(start = 16.dp, end = 16.dp, bottom = BottomGap),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AppButton(
                text = stringResource(R.string.auth_location_allow),
                onClick = onAllow,
                enabled = !state.requesting,
                testTag = "auth_location_allow",
            )
            AppButton(
                text = stringResource(R.string.auth_location_manual),
                onClick = onManual,
                type = AppButtonType.Tertiary,
                enabled = !state.requesting,
                testTag = "auth_location_manual",
            )
        }
    }
}

private val BottomGap = 12.dp
private const val TopGapFraction = 0.17f
private val TopGapMin = 24.dp
private val TopGapMax = 136.dp
private const val ArtFraction = 0.225f
private val ArtMin = 112.dp
private val ArtMax = 180.dp
private const val PinScale = 88f / 180f
private const val PinLift = 6f / 180f

@AppScreenPreviews
@Composable
private fun LocationAccessPreview() {
    AppTheme(darkTheme = false) { LocationAccessContent(LocationAccessUiState(), {}, {}) }
}
