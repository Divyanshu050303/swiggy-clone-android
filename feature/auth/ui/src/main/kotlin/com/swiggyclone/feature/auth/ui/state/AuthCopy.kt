package com.swiggyclone.feature.auth.ui.state

import com.swiggyclone.core.common.result.AppError
import com.swiggyclone.core.common.result.ErrorKind
import com.swiggyclone.core.security.validation.InputValidator

object AuthCopy {
    object Splash {
        const val BRAND = "Swiggy"
        const val TAGLINE = "Private learning clone"
    }

    object Location {
        const val TITLE = "Allow location access"
        const val BODY = "We need your location to show restaurants near you, accurate delivery times and offers available in your area."
        const val ALLOW = "ALLOW LOCATION ACCESS"
        const val MANUAL = "Enter location manually"
    }

    object Login {
        const val HEADING = "Login or Signup"
        const val COUNTRY_CODE = "+91"
        const val PLACEHOLDER = "Enter phone number"
        const val CONTINUE = "CONTINUE"
        const val TERMS = "By clicking, I accept the Terms & Conditions & Privacy Policy"
        const val SEND_FAILED = "Couldn't send the OTP. Try again."
    }

    object Otp {
        const val HEADING = "Enter verification code"
        const val NOT_RECEIVED = "Didn't receive the OTP?"
        const val RESEND = "Resend OTP"
        const val VERIFY = "VERIFY AND PROCEED"
        const val VERIFY_FAILED = "Couldn't verify the OTP. Try again."
        const val RESENT = "A new OTP has been sent."
        fun sentTo(phone: String) = "We've sent an OTP to ${Login.COUNTRY_CODE} ${InputValidator.formatPhone(phone)}"
        fun resendIn(seconds: Int) = "Resend in ${countdown(seconds)}"
        fun locked(seconds: Int) = "Too many incorrect attempts. Try again in ${countdown(seconds)}."
    }

    fun countdown(seconds: Int): String = "%02d:%02d".format(seconds / 60, seconds % 60)

    fun sendOtpError(error: AppError): String = when (error.kind) {
        ErrorKind.Offline -> error.message
        ErrorKind.Timeout, ErrorKind.Server, ErrorKind.Unknown -> Login.SEND_FAILED
        else -> error.retryAfterSec?.let(Otp::locked) ?: error.message
    }

    fun verifyOtpError(error: AppError): String = when (error.kind) {
        ErrorKind.Offline -> error.message
        ErrorKind.Timeout, ErrorKind.Server, ErrorKind.Unknown -> Otp.VERIFY_FAILED
        else -> error.message
    }
}
