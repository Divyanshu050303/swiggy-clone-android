package com.swiggyclone.feature.auth.data

import com.swiggyclone.core.common.result.AppResult
import com.swiggyclone.core.common.result.ErrorKind
import com.swiggyclone.core.datastore.UserPreferences
import com.swiggyclone.core.network.connectivity.ConnectivityObserver
import com.swiggyclone.core.network.error.ErrorMapper
import com.swiggyclone.core.network.serialization.JsonConfig
import com.swiggyclone.core.security.authentication.SessionManager
import com.swiggyclone.feature.auth.data.fake.FakeAuthRemoteDataSource
import com.swiggyclone.feature.auth.data.repository.AuthRepositoryImpl
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthRepositoryImplTest {
    private val online = MutableStateFlow(true)
    private val connectivity = mockk<ConnectivityObserver> { every { isOnline } returns online }
    private val session = mockk<SessionManager>(relaxed = true)
    private val preferences = mockk<UserPreferences>(relaxed = true)
    private val repository = AuthRepositoryImpl(
        remote = FakeAuthRemoteDataSource(connectivity, latencyMs = 0, nowMs = { 0L }),
        errorMapper = ErrorMapper(JsonConfig.default),
        session = session,
        preferences = preferences,
    )

    @Test fun `sendOtp returns the challenge for the local number`() = runTest {
        val result = repository.sendOtp("9876543210")

        val challenge = (result as AppResult.Success).data
        assertEquals("9876543210", challenge.phone)
        assertEquals(30, challenge.resendAfterSec)
    }

    @Test fun `verifyOtp stores the session through SessionManager`() = runTest {
        val result = repository.verifyOtp("9876543210", "123456")

        assertTrue(result is AppResult.Success)
        verify { session.start(match { it.accessToken.isNotBlank() }, "user-9876543210", "9876543210") }
    }

    @Test fun `wrong code maps to a validation error with the attempts message`() = runTest {
        val error = (repository.verifyOtp("9876543210", "000000") as AppResult.Failure).error

        assertEquals(ErrorKind.Validation, error.kind)
        assertEquals("invalid_code", error.code)
        assertEquals("Incorrect OTP. 2 attempts left.", error.message)
        verify(exactly = 0) { session.start(any(), any(), any()) }
    }

    @Test fun `third wrong code maps to a lock with retry after`() = runTest {
        repeat(2) { repository.verifyOtp("9876543210", "000000") }

        val error = (repository.verifyOtp("9876543210", "000000") as AppResult.Failure).error

        assertEquals(ErrorKind.RateLimited, error.kind)
        assertEquals(60, error.retryAfterSec)
    }

    @Test fun `offline maps to the offline error`() = runTest {
        online.value = false

        val error = (repository.sendOtp("9876543210") as AppResult.Failure).error

        assertEquals(ErrorKind.Offline, error.kind)
    }
}
