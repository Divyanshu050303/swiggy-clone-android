package com.swiggyclone.feature.auth.api.domain.model

data class OtpChallenge(
    val phone: String,
    val expiresInSec: Int,
    val resendAfterSec: Int,
)

enum class LaunchDestination { LocationAccess, Login, Home }

object AuthErrorCode {
    const val INVALID_PHONE = "invalid_phone"
    const val INVALID_CODE = "invalid_code"
    const val CODE_LOCKED = "code_locked"
    const val OTP_INCOMPLETE = "otp_incomplete"
}

object AuthRuleMessage {
    const val INVALID_PHONE = "Enter a valid 10-digit mobile number."
    const val INCOMPLETE_OTP = "Enter the full 6-digit code."
}
