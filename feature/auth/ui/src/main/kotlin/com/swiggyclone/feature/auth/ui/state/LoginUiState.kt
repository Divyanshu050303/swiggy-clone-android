package com.swiggyclone.feature.auth.ui.state

import com.swiggyclone.core.security.validation.InputValidator
import com.swiggyclone.core.security.validation.InputValidator.PhoneValidity
import com.swiggyclone.feature.auth.api.domain.model.AuthRuleMessage

data class LoginUiState(
    val phone: String = "",
    val loading: Boolean = false,
    val serverError: String? = null,
) {
    val validity: PhoneValidity get() = InputValidator.validatePhone(phone)

    val error: String? get() = serverError ?: AuthRuleMessage.INVALID_PHONE.takeIf { validity == PhoneValidity.Invalid }

    val canSubmit: Boolean get() = validity == PhoneValidity.Valid && !loading
}

sealed interface LoginEvent {
    data class OtpSent(val phone: String) : LoginEvent
}
