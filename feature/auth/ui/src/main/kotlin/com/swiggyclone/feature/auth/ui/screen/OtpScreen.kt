package com.swiggyclone.feature.auth.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.swiggyclone.core.designsystem.components.AppButton
import com.swiggyclone.core.designsystem.components.AppOtpInput
import com.swiggyclone.core.designsystem.icon.AppIcons
import com.swiggyclone.core.designsystem.layout.contentWidth
import com.swiggyclone.core.designsystem.preview.AppScreenPreviews
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.security.validation.InputValidator
import com.swiggyclone.core.ui.text.UiText
import com.swiggyclone.core.ui.text.asString
import com.swiggyclone.feature.auth.ui.R
import com.swiggyclone.feature.auth.ui.components.StatusBarIcons
import com.swiggyclone.feature.auth.ui.state.AuthCopy
import com.swiggyclone.feature.auth.ui.state.OtpEvent
import com.swiggyclone.feature.auth.ui.state.OtpUiState
import com.swiggyclone.feature.auth.ui.viewmodel.OtpViewModel

@Composable
fun OtpScreen(
    onBack: () -> Unit,
    onVerified: () -> Unit,
    viewModel: OtpViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val verified by rememberUpdatedState(onVerified)
    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                OtpEvent.Verified -> verified()
            }
        }
    }
    OtpContent(
        state = state,
        onBack = onBack,
        onCodeChange = viewModel::onCodeChange,
        onVerify = viewModel::verify,
        onResend = viewModel::resend,
    )
}

@Composable
internal fun OtpContent(
    state: OtpUiState,
    onBack: () -> Unit,
    onCodeChange: (String) -> Unit,
    onVerify: () -> Unit,
    onResend: () -> Unit,
    autoFocus: Boolean = true,
) {
    val c = AppTheme.colors
    val type = AppTheme.typography
    StatusBarIcons(dark = true)
    Column(
        Modifier.fillMaxSize().background(c.bgDefault).statusBarsPadding().navigationBarsPadding().imePadding()
            .testTag("auth_otp"),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            Modifier.align(Alignment.Start).size(48.dp).clickable(role = Role.Button, onClick = onBack).testTag("auth_otp_back"),
            contentAlignment = Alignment.Center,
        ) {
            Icon(painterResource(AppIcons.ArrowLeft), contentDescription = stringResource(R.string.auth_otp_back), tint = c.textPrimary, modifier = Modifier.size(24.dp))
        }
        Column(Modifier.weight(1f).contentWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
            Spacer(Modifier.height(24.dp))
            Text(stringResource(R.string.auth_otp_heading), style = type.headlineLarge, color = c.textPrimary)
            Spacer(Modifier.height(12.dp))
            Text(
                AuthCopy.sentTo(state.phone).asString(),
                style = type.bodyMedium,
                color = c.textSecondary,
                modifier = Modifier.testTag("auth_otp_sent_to"),
            )
            Spacer(Modifier.height(24.dp))
            AppOtpInput(
                value = state.code,
                onValueChange = onCodeChange,
                length = InputValidator.OTP_LENGTH,
                isError = state.isError,
                enabled = !state.verifying,
                autoFocus = autoFocus,
                onDone = onVerify,
                testTag = "auth_otp_input",
            )
            state.message?.let {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = it.asString(),
                    style = type.bodySmall,
                    color = if (state.isError) c.statusError else c.statusSuccess,
                    modifier = Modifier.testTag("auth_otp_message"),
                )
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(stringResource(R.string.auth_otp_not_received), style = type.bodySmall, color = c.textSecondary)
                if (state.resendInSec > 0) {
                    Text(
                        AuthCopy.resendIn(state.resendInSec).asString(),
                        style = type.labelMedium,
                        color = c.textTertiary,
                        modifier = Modifier.testTag("auth_otp_resend_timer"),
                    )
                } else {
                    Text(
                        stringResource(R.string.auth_otp_resend),
                        style = type.labelMedium,
                        color = if (state.canResend) c.textBrand else c.textDisabled,
                        modifier = Modifier.clickable(enabled = state.canResend, role = Role.Button, onClick = onResend)
                            .testTag("auth_otp_resend"),
                    )
                }
            }
        }
        AppButton(
            text = stringResource(R.string.auth_otp_verify),
            onClick = onVerify,
            enabled = state.canVerify || state.verifying,
            loading = state.verifying,
            modifier = Modifier.contentWidth().padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = BottomGap),
            testTag = "auth_otp_verify",
        )
    }
}

private val BottomGap = 8.dp

@AppScreenPreviews
@Composable
private fun OtpPreview() {
    AppTheme(darkTheme = false) {
        OtpContent(OtpUiState(phone = "9876543210", code = "482", resendInSec = 24), {}, {}, {}, {}, autoFocus = false)
    }
}

@AppScreenPreviews
@Composable
private fun OtpErrorPreview() {
    AppTheme(darkTheme = false) {
        OtpContent(
            OtpUiState(phone = "9876543210", code = "482019", resendInSec = 0, error = UiText.Plural(R.plurals.auth_otp_attempts_left, 2)),
            {}, {}, {}, {}, autoFocus = false,
        )
    }
}
