package com.swiggyclone.feature.auth.data.mapper

import com.swiggyclone.core.security.authentication.AuthTokens
import com.swiggyclone.core.security.validation.InputValidator
import com.swiggyclone.feature.auth.api.domain.model.OtpChallenge
import com.swiggyclone.feature.auth.data.remote.SendOtpResponseDto
import com.swiggyclone.feature.auth.data.remote.TokenPairResponseDto

internal fun SendOtpResponseDto.toChallenge(phone: String) = OtpChallenge(
    phone = phone,
    expiresInSec = expiresIn ?: InputValidator.OTP_VALID_SEC,
    resendAfterSec = resendAfter ?: InputValidator.OTP_RESEND_AFTER_SEC,
)

internal fun TokenPairResponseDto.toTokens() = AuthTokens(accessToken = accessToken, refreshToken = refreshToken)
