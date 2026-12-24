package com.swiggyclone.feature.auth.data.remote

import com.swiggyclone.core.network.config.ApiEndpoints
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthRemoteDataSource {
    @POST(ApiEndpoints.Auth.SEND_OTP)
    suspend fun sendOtp(@Body body: SendOtpRequestDto): SendOtpResponseDto

    @POST(ApiEndpoints.Auth.VERIFY_OTP)
    suspend fun verifyOtp(@Body body: VerifyOtpRequestDto): TokenPairResponseDto
}
