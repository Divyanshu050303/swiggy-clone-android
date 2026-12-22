package com.swiggyclone.core.security.validation

object InputValidator {
    const val PHONE_LENGTH = 10
    const val OTP_LENGTH = 6
    const val OTP_RESEND_AFTER_SEC = 30
    const val OTP_VALID_SEC = 300
    private const val COUNTRY_CODE = "+91"

    enum class PhoneValidity { Incomplete, Invalid, Valid }

    fun normalizePhone(raw: String): String {
        var digits = raw.filter(Char::isDigit)
        if (digits.length == PHONE_LENGTH + 2 && digits.startsWith("91")) digits = digits.drop(2)
        return digits.take(PHONE_LENGTH)
    }

    fun validatePhone(digits: String): PhoneValidity = when {
        digits.length < PHONE_LENGTH -> PhoneValidity.Incomplete
        digits.first() !in '6'..'9' || digits.all { it == digits.first() } -> PhoneValidity.Invalid
        else -> PhoneValidity.Valid
    }

    fun toE164(digits: String): String = COUNTRY_CODE + digits

    fun formatPhone(digits: String): String =
        if (digits.length == PHONE_LENGTH) "${digits.take(5)} ${digits.drop(5)}" else digits

    fun normalizeOtp(raw: String, length: Int = OTP_LENGTH): String = raw.filter(Char::isDigit).take(length)

    fun isOtpComplete(code: String, length: Int = OTP_LENGTH): Boolean =
        code.length == length && code.all(Char::isDigit)
}
