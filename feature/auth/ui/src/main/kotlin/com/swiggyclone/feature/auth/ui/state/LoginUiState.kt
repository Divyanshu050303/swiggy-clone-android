package com.swiggyclone.feature.auth.ui.state

import com.swiggyclone.core.security.validation.InputValidator
import com.swiggyclone.core.security.validation.InputValidator.PhoneValidity
import com.swiggyclone.core.ui.text.UiText

data class LoginUiState(
    val phone: String = "",
    val loading: Boolean = false,
    val serverError: UiText? = null,
) {
    val validity: PhoneValidity get() = InputValidator.validatePhone(phone)

    val error: UiText? get() = serverError ?: AuthCopy.invalidPhone.takeIf { validity == PhoneValidity.Invalid }

    val canSubmit: Boolean get() = validity == PhoneValidity.Valid && !loading
}

sealed interface LoginEvent {
    data class OtpSent(val phone: String) : LoginEvent
}
