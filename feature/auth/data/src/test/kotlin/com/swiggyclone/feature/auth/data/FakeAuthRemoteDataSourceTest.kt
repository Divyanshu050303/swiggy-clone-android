package com.swiggyclone.feature.auth.data

import com.swiggyclone.core.common.result.ErrorKind
import com.swiggyclone.core.network.connectivity.ConnectivityObserver
import com.swiggyclone.core.network.error.NetworkException
import com.swiggyclone.feature.auth.api.domain.model.AuthErrorCode
import com.swiggyclone.feature.auth.data.fake.FakeAuthRemoteDataSource
import com.swiggyclone.feature.auth.data.remote.SendOtpRequestDto
import com.swiggyclone.feature.auth.data.remote.VerifyOtpRequestDto
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.io.IOException

class FakeAuthRemoteDataSourceTest {
    private val online = MutableStateFlow(true)
    private val connectivity = mockk<ConnectivityObserver> { every { isOnline } returns online }
    private var now = 1_000_000L
    private val fake = FakeAuthRemoteDataSource(connectivity, latencyMs = 0, nowMs = { now })

    @Test fun `any valid number gets an otp`() = runTest {
        val response = fake.sendOtp(SendOtpRequestDto(PHONE))
        assertEquals(30, response.resendAfter)
    }

    @Test fun `an invalid number is rejected`() = runTest {
        val error = failure { fake.sendOtp(SendOtpRequestDto("+911234567890")) }
        assertEquals(AuthErrorCode.INVALID_PHONE, error.code)
    }

    @Test fun `123456 verifies and returns tokens`() = runTest {
        val tokens = fake.verifyOtp(VerifyOtpRequestDto(PHONE, "123456", "app"))
        assertTrue(tokens.accessToken.isNotBlank())
        assertEquals("user-9876543210", tokens.userId)
    }

    @Test fun `wrong codes count down attempts then lock with retry_after_sec`() = runTest {
        val first = failure { fake.verifyOtp(VerifyOtpRequestDto(PHONE, "000000", "app")) }
        assertEquals(AuthErrorCode.INVALID_CODE, first.code)
        assertEquals("Incorrect OTP. 2 attempts left.", first.message)
        assertEquals("2", first.meta["attempts_left"])

        val second = failure { fake.verifyOtp(VerifyOtpRequestDto(PHONE, "000000", "app")) }
        assertEquals("Incorrect OTP. 1 attempt left.", second.message)

        val third = failure { fake.verifyOtp(VerifyOtpRequestDto(PHONE, "000000", "app")) }
        assertEquals(AuthErrorCode.CODE_LOCKED, third.code)
        assertEquals(ErrorKind.RateLimited, third.kind)
        assertEquals("60", third.meta["retry_after_sec"])

        now += 15_000
        val stillLocked = failure { fake.verifyOtp(VerifyOtpRequestDto(PHONE, "123456", "app")) }
        assertEquals("45", stillLocked.meta["retry_after_sec"])

        now += 45_000
        assertTrue(fake.verifyOtp(VerifyOtpRequestDto(PHONE, "123456", "app")).accessToken.isNotBlank())
    }

    @Test fun `offline throws an io exception`() = runTest {
        online.value = false
        try {
            fake.sendOtp(SendOtpRequestDto(PHONE))
            fail("expected IOException")
        } catch (_: IOException) {
        }
    }

    private suspend fun failure(block: suspend () -> Unit) = try {
        block()
        fail("expected NetworkException")
        error("unreachable")
    } catch (e: NetworkException) {
        e.error
    }

    private companion object {
        const val PHONE = "+919876543210"
    }
}
