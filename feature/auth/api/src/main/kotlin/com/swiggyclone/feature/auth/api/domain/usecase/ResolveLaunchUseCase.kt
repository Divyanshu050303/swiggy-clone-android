package com.swiggyclone.feature.auth.api.domain.usecase

import com.swiggyclone.feature.auth.api.domain.model.LaunchDestination
import com.swiggyclone.feature.auth.api.domain.repository.AuthRepository
import javax.inject.Inject

class ResolveLaunchUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(locationGranted: Boolean): LaunchDestination = when {
        repository.restoreSession() -> LaunchDestination.Home
        !locationGranted && !repository.locationPromptShown() -> LaunchDestination.LocationAccess
        else -> LaunchDestination.Login
    }
}
