package com.swiggyclone.feature.auth.api.domain.usecase

import com.swiggyclone.core.common.result.AppError
import com.swiggyclone.core.common.result.AppResult
import com.swiggyclone.core.security.validation.InputValidator
import com.swiggyclone.feature.auth.api.domain.model.AuthErrorCode
import com.swiggyclone.feature.auth.api.domain.model.AuthRuleMessage
import com.swiggyclone.feature.auth.api.domain.model.OtpChallenge
import com.swiggyclone.feature.auth.api.domain.repository.AuthRepository
import javax.inject.Inject

class SendOtpUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(rawPhone: String): AppResult<OtpChallenge> {
        val phone = InputValidator.normalizePhone(rawPhone)
        if (InputValidator.validatePhone(phone) != InputValidator.PhoneValidity.Valid) {
            return AppResult.Failure(AppError.rule(AuthRuleMessage.INVALID_PHONE, AuthErrorCode.INVALID_PHONE))
        }
        return repository.sendOtp(phone)
    }
}
