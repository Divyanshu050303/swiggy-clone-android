package com.swiggyclone.core.network.error

import com.swiggyclone.core.common.result.ErrorKind
import com.swiggyclone.core.network.serialization.JsonConfig
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.SocketTimeoutException

class ErrorMapperTest {
    private val mapper = ErrorMapper(JsonConfig.default)

    private fun http(status: Int, body: String) =
        HttpException(Response.error<Any>(status, body.toResponseBody("application/json".toMediaType())))

    @Test fun `nested error envelope gives code, message, rule and retry-after`() {
        val error = mapper.map(
            http(429, """{"error":{"code":"too_many_requests","message":"Too many attempts.","rule_id":"RATE-1","meta":{"retry_after_sec":30}}}"""),
        ).toAppError()
        assertEquals(ErrorKind.RateLimited, error.kind)
        assertEquals("too_many_requests", error.code)
        assertEquals("Too many attempts.", error.message)
        assertEquals("RATE-1", error.ruleId)
        assertEquals(30, error.retryAfterSec)
    }

    @Test fun `flat error envelope is understood too`() {
        val error = mapper.map(http(409, """{"error":"Conflict","code":"cart_changed","message":"Cart changed"}"""))
        assertEquals(ErrorKind.Conflict, error.kind)
        assertEquals("cart_changed", error.code)
        assertEquals("Cart changed", error.message)
    }

    @Test fun `no body falls back to the default copy for the status`() {
        val error = mapper.map(http(500, "")).toAppError()
        assertEquals(ErrorKind.Server, error.kind)
        assertEquals("Something went wrong on our side. Try again.", error.message)
    }

    @Test fun `io failures are offline or timeout`() {
        assertEquals(ErrorKind.Offline, mapper.map(IOException()).kind)
        assertEquals(ErrorKind.Timeout, mapper.map(SocketTimeoutException()).kind)
    }
}
