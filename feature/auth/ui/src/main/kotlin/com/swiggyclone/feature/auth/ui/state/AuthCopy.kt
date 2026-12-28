package com.swiggyclone.feature.auth.ui.state

import com.swiggyclone.core.common.result.AppError
import com.swiggyclone.core.common.result.ErrorKind
import com.swiggyclone.core.security.validation.InputValidator
import com.swiggyclone.core.ui.text.UiText
import com.swiggyclone.core.ui.text.toUiText
import com.swiggyclone.feature.auth.api.domain.model.AuthErrorCode
import com.swiggyclone.feature.auth.ui.R
import java.util.Locale

object AuthCopy {
    const val COUNTRY_CODE = "+91"
    const val ATTEMPTS_LEFT = "attempts_left"

    val invalidPhone: UiText = UiText.Res(R.string.auth_login_invalid_phone)
    val resent: UiText = UiText.Res(R.string.auth_otp_resent)

    fun sentTo(phone: String): UiText =
        UiText.Res(R.string.auth_otp_sent_to, listOf("$COUNTRY_CODE ${InputValidator.formatPhone(phone)}"))

    fun resendIn(seconds: Int): UiText = UiText.Res(R.string.auth_otp_resend_in, listOf(countdown(seconds)))

    fun locked(seconds: Int): UiText = UiText.Res(R.string.auth_otp_locked, listOf(countdown(seconds)))

    fun countdown(seconds: Int): String = String.format(Locale.ROOT, "%02d:%02d", seconds / 60, seconds % 60)

    fun sendOtpError(error: AppError): UiText = when (error.kind) {
        ErrorKind.Offline -> error.toUiText()
        ErrorKind.Timeout, ErrorKind.Server, ErrorKind.Unknown -> UiText.Res(R.string.auth_login_send_failed)
        else -> error.retryAfterSec?.let(::locked) ?: ruleError(error)
    }

    fun verifyOtpError(error: AppError): UiText = when (error.kind) {
        ErrorKind.Offline -> error.toUiText()
        ErrorKind.Timeout, ErrorKind.Server, ErrorKind.Unknown -> UiText.Res(R.string.auth_otp_verify_failed)
        else -> ruleError(error)
    }

    private fun ruleError(error: AppError): UiText = when (error.code) {
        AuthErrorCode.INVALID_PHONE -> invalidPhone
        AuthErrorCode.OTP_INCOMPLETE -> UiText.Res(R.string.auth_otp_incomplete)
        AuthErrorCode.INVALID_CODE -> error.meta[ATTEMPTS_LEFT]?.toIntOrNull()
            ?.let { UiText.Plural(R.plurals.auth_otp_attempts_left, it) }
            ?: UiText.Res(R.string.auth_otp_incorrect)
        else -> error.toUiText()
    }
}
