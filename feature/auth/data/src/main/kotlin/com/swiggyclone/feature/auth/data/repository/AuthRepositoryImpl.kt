package com.swiggyclone.feature.auth.data.repository

import com.swiggyclone.core.common.result.AppResult
import com.swiggyclone.core.common.result.map
import com.swiggyclone.core.datastore.UserPreferences
import com.swiggyclone.core.network.config.ApiEndpoints
import com.swiggyclone.core.network.error.ErrorMapper
import com.swiggyclone.core.network.result.NetworkResult
import com.swiggyclone.core.network.result.safeApiCall
import com.swiggyclone.core.network.result.toAppResult
import com.swiggyclone.core.security.authentication.SessionManager
import com.swiggyclone.core.security.authentication.SessionState
import com.swiggyclone.core.security.validation.InputValidator
import com.swiggyclone.feature.auth.api.domain.model.OtpChallenge
import com.swiggyclone.feature.auth.api.domain.repository.AuthRepository
import com.swiggyclone.feature.auth.data.mapper.toChallenge
import com.swiggyclone.feature.auth.data.mapper.toTokens
import com.swiggyclone.feature.auth.data.remote.AuthRemoteDataSource
import com.swiggyclone.feature.auth.data.remote.SendOtpRequestDto
import com.swiggyclone.feature.auth.data.remote.VerifyOtpRequestDto
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val remote: AuthRemoteDataSource,
    private val errorMapper: ErrorMapper,
    private val session: SessionManager,
    private val preferences: UserPreferences,
) : AuthRepository {

    override suspend fun sendOtp(phone: String): AppResult<OtpChallenge> =
        safeApiCall(errorMapper) { remote.sendOtp(SendOtpRequestDto(InputValidator.toE164(phone))) }
            .toAppResult()
            .map { it.toChallenge(phone) }

    override suspend fun verifyOtp(phone: String, code: String): AppResult<Unit> {
        val request = VerifyOtpRequestDto(InputValidator.toE164(phone), code, ApiEndpoints.AUTH_APP_ID)
        return when (val result = safeApiCall(errorMapper) { remote.verifyOtp(request) }) {
            is NetworkResult.Success -> {
                session.start(result.data.toTokens(), result.data.userId, phone)
                AppResult.Success(Unit)
            }
            is NetworkResult.Failure -> result.toAppResult()
        }
    }

    override fun restoreSession(): Boolean = session.restore() is SessionState.SignedIn

    override suspend fun locationPromptShown(): Boolean = preferences.permissionsPromptShown.first()

    override suspend fun markLocationPromptShown() = preferences.setPermissionsPromptShown()
}
