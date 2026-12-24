package com.swiggyclone.feature.auth.api.domain.repository

import com.swiggyclone.core.common.result.AppResult
import com.swiggyclone.feature.auth.api.domain.model.OtpChallenge

interface AuthRepository {

    suspend fun sendOtp(phone: String): AppResult<OtpChallenge>

    suspend fun verifyOtp(phone: String, code: String): AppResult<Unit>

    fun restoreSession(): Boolean

    suspend fun locationPromptShown(): Boolean

    suspend fun markLocationPromptShown()
}
