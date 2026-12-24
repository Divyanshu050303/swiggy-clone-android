package com.swiggyclone.feature.auth.api.domain.usecase

import com.swiggyclone.feature.auth.api.domain.repository.AuthRepository
import javax.inject.Inject

class MarkLocationPromptShownUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke() = repository.markLocationPromptShown()
}
