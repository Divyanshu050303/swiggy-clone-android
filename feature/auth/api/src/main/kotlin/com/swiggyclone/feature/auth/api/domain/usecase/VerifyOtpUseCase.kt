package com.swiggyclone.feature.auth.api.domain.usecase

import com.swiggyclone.core.common.result.AppError
import com.swiggyclone.core.common.result.AppResult
import com.swiggyclone.core.security.validation.InputValidator
import com.swiggyclone.feature.auth.api.domain.model.AuthErrorCode
import com.swiggyclone.feature.auth.api.domain.model.AuthRuleMessage
import com.swiggyclone.feature.auth.api.domain.repository.AuthRepository
import javax.inject.Inject

class VerifyOtpUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(phone: String, code: String): AppResult<Unit> {
        if (!InputValidator.isOtpComplete(code)) {
            return AppResult.Failure(AppError.rule(AuthRuleMessage.INCOMPLETE_OTP, AuthErrorCode.OTP_INCOMPLETE))
        }
        return repository.verifyOtp(phone, code)
    }
}
