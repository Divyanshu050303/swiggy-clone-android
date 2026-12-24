package com.swiggyclone.feature.auth.ui.state

import com.swiggyclone.core.security.validation.InputValidator

data class OtpUiState(
    val phone: String,
    val code: String = "",
    val verifying: Boolean = false,
    val resending: Boolean = false,
    val resendInSec: Int = InputValidator.OTP_RESEND_AFTER_SEC,
    val lockedForSec: Int = 0,
    val error: String? = null,
    val info: String? = null,
) {
    val locked: Boolean get() = lockedForSec > 0
    val isError: Boolean get() = error != null || locked
    val message: String? get() = if (locked) AuthCopy.Otp.locked(lockedForSec) else error ?: info
    val canVerify: Boolean get() = InputValidator.isOtpComplete(code) && !verifying && !resending && !locked
    val canResend: Boolean get() = resendInSec == 0 && !resending && !verifying && !locked
}

sealed interface OtpEvent {
    data object Verified : OtpEvent
}
