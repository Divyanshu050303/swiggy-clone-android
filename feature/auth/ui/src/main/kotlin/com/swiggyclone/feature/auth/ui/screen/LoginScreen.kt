package com.swiggyclone.feature.auth.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.swiggyclone.core.designsystem.components.AppButton
import com.swiggyclone.core.designsystem.layout.contentWidth
import com.swiggyclone.core.designsystem.preview.AppScreenPreviews
import com.swiggyclone.core.designsystem.theme.AppTheme
import com.swiggyclone.core.ui.language.LanguageSwitch
import com.swiggyclone.core.ui.text.asString
import com.swiggyclone.feature.auth.ui.R
import com.swiggyclone.feature.auth.ui.components.AuthHeading
import com.swiggyclone.feature.auth.ui.components.LoginHero
import com.swiggyclone.feature.auth.ui.components.PhoneField
import com.swiggyclone.feature.auth.ui.components.StatusBarIcons
import com.swiggyclone.feature.auth.ui.components.TermsText
import com.swiggyclone.feature.auth.ui.state.LoginEvent
import com.swiggyclone.feature.auth.ui.state.LoginUiState
import com.swiggyclone.feature.auth.ui.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    onOtpSent: (phone: String) -> Unit,
    viewModel: LoginViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val otpSent by rememberUpdatedState(onOtpSent)
    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is LoginEvent.OtpSent -> otpSent(event.phone)
            }
        }
    }
    LoginContent(state = state, onPhoneChange = viewModel::onPhoneChange, onSubmit = viewModel::submit)
}

@Composable
internal fun LoginContent(
    state: LoginUiState,
    onPhoneChange: (String) -> Unit,
    onSubmit: () -> Unit,
) {
    val c = AppTheme.colors
    StatusBarIcons(dark = false)
    Column(
        Modifier.fillMaxSize().background(c.bgDefault).imePadding().verticalScroll(rememberScrollState())
            .navigationBarsPadding().testTag("auth_login"),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(contentAlignment = Alignment.TopEnd) {
            LoginHero()
            LanguageSwitch(Modifier.statusBarsPadding().padding(top = 8.dp, end = 16.dp), testTag = "auth_login_language")
        }
        Column(
            Modifier.contentWidth().padding(start = 16.dp, end = 16.dp, top = 28.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            AuthHeading(stringResource(R.string.auth_login_heading))
            Column {
                PhoneField(
                    phone = state.phone,
                    onPhoneChange = onPhoneChange,
                    isError = state.error != null,
                    enabled = !state.loading,
                    onDone = onSubmit,
                )
                state.error?.let {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = it.asString(),
                        style = AppTheme.typography.bodySmall,
                        color = c.statusError,
                        modifier = Modifier.testTag("auth_login_error"),
                    )
                }
            }
            AppButton(
                text = stringResource(R.string.auth_login_continue),
                onClick = onSubmit,
                enabled = state.canSubmit || state.loading,
                loading = state.loading,
                testTag = "auth_login_continue",
            )
            TermsText()
        }
    }
}

@AppScreenPreviews
@Composable
private fun LoginEmptyPreview() {
    AppTheme(darkTheme = false) { LoginContent(LoginUiState(), {}, {}) }
}

@AppScreenPreviews
@Composable
private fun LoginFilledPreview() {
    AppTheme(darkTheme = false) { LoginContent(LoginUiState(phone = "9876543210"), {}, {}) }
}
