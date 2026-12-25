@file:OptIn(kotlinx.serialization.InternalSerializationApi::class)

package com.swiggyclone.feature.auth.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SendOtpRequestDto(val phone: String)

@Serializable
data class SendOtpResponseDto(
    @SerialName("expires_in") val expiresIn: Int? = null,
    @SerialName("resend_after") val resendAfter: Int? = null,
)

@Serializable
data class VerifyOtpRequestDto(val phone: String, val code: String, val app: String)

@Serializable
data class TokenPairResponseDto(
    @SerialName("access_token") val accessToken: String,
    @SerialName("refresh_token") val refreshToken: String,
    @SerialName("expires_in") val expiresIn: Int? = null,
    @SerialName("user_id") val userId: String,
)
