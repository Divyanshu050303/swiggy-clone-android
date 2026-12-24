package com.swiggyclone.feature.auth.data.fake

import com.swiggyclone.core.common.result.ErrorKind
import com.swiggyclone.core.network.connectivity.ConnectivityObserver
import com.swiggyclone.core.network.error.ApiError
import com.swiggyclone.core.network.error.NetworkException
import com.swiggyclone.feature.auth.api.domain.model.AuthErrorCode
import com.swiggyclone.feature.auth.data.remote.AuthRemoteDataSource
import com.swiggyclone.feature.auth.data.remote.SendOtpRequestDto
import com.swiggyclone.feature.auth.data.remote.SendOtpResponseDto
import com.swiggyclone.feature.auth.data.remote.TokenPairResponseDto
import com.swiggyclone.feature.auth.data.remote.VerifyOtpRequestDto
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import java.io.IOException
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeAuthRemoteDataSource(
    private val connectivity: ConnectivityObserver,
    private val latencyMs: Long,
    private val nowMs: () -> Long,
) : AuthRemoteDataSource {

    @Inject constructor(connectivity: ConnectivityObserver) : this(connectivity, LATENCY_MS, System::currentTimeMillis)

    private val failures = ConcurrentHashMap<String, Int>()
    private val lockedUntil = ConcurrentHashMap<String, Long>()

    override suspend fun sendOtp(body: SendOtpRequestDto): SendOtpResponseDto {
        simulateNetwork()
        if (!PHONE.matches(body.phone)) throw error(400, ErrorKind.Validation, AuthErrorCode.INVALID_PHONE, "Enter a valid 10-digit mobile number.")
        lockError(body.phone)?.let { throw it }
        failures.remove(body.phone)
        return SendOtpResponseDto(expiresIn = OTP_TTL_SEC, resendAfter = RESEND_AFTER_SEC)
    }

    override suspend fun verifyOtp(body: VerifyOtpRequestDto): TokenPairResponseDto {
        simulateNetwork()
        lockError(body.phone)?.let { throw it }
        if (body.code == VALID_CODE) {
            failures.remove(body.phone)
            return TokenPairResponseDto(
                accessToken = "fake-access-" + UUID.randomUUID(),
                refreshToken = "fake-refresh-" + UUID.randomUUID(),
                expiresIn = TOKEN_TTL_SEC,
                userId = "user-" + body.phone.takeLast(10),
            )
        }
        val failed = (failures[body.phone] ?: 0) + 1
        failures[body.phone] = failed
        val left = MAX_ATTEMPTS - failed
        if (left <= 0) {
            failures.remove(body.phone)
            lockedUntil[body.phone] = nowMs() + LOCK_SEC * 1_000L
            throw lockedError(LOCK_SEC)
        }
        throw error(
            status = 400,
            kind = ErrorKind.Validation,
            code = AuthErrorCode.INVALID_CODE,
            message = "Incorrect OTP. $left ${if (left == 1) "attempt" else "attempts"} left.",
            meta = mapOf("attempts_left" to left.toString()),
        )
    }

    private suspend fun simulateNetwork() {
        if (!connectivity.isOnline.first()) throw IOException("offline")
        delay(latencyMs)
    }

    private fun lockError(phone: String): NetworkException? {
        val until = lockedUntil[phone] ?: return null
        val remainingMs = until - nowMs()
        if (remainingMs <= 0) {
            lockedUntil.remove(phone)
            return null
        }
        return lockedError(((remainingMs + 999) / 1_000).toInt())
    }

    private fun lockedError(retryAfterSec: Int) = error(
        status = 429,
        kind = ErrorKind.RateLimited,
        code = AuthErrorCode.CODE_LOCKED,
        message = "Too many incorrect attempts.",
        meta = mapOf("retry_after_sec" to retryAfterSec.toString()),
    )

    private fun error(status: Int, kind: ErrorKind, code: String, message: String, meta: Map<String, String> = emptyMap()) =
        NetworkException(ApiError(kind = kind, status = status, code = code, message = message, meta = meta))

    companion object {
        const val VALID_CODE = "123456"
        const val MAX_ATTEMPTS = 3
        const val LOCK_SEC = 60
        const val LATENCY_MS = 800L
        private const val OTP_TTL_SEC = 300
        private const val RESEND_AFTER_SEC = 30
        private const val TOKEN_TTL_SEC = 3_600
        private val PHONE = Regex("""\+91[6-9]\d{9}""")
    }
}
