package com.swiggyclone.core.network.error

import com.swiggyclone.core.common.result.ErrorKind
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ErrorMapper @Inject constructor(
    private val json: Json,
) {
    fun map(throwable: Throwable): ApiError = when (throwable) {
        is NetworkException -> throwable.error
        is HttpException -> fromResponse(throwable.code(), throwable.response()?.errorBody()?.string())
        is SocketTimeoutException -> ApiError(ErrorKind.Timeout)
        is IOException -> ApiError(ErrorKind.Offline)

        is SerializationException -> ApiError(ErrorKind.Server)
        else -> ApiError(ErrorKind.Unknown)
    }

    fun fromResponse(status: Int, body: String?): ApiError {
        val parsed = parseBody(body)
        return parsed.copy(kind = kindFor(status), status = status)
    }

    fun peekErrorCode(response: okhttp3.Response): String? =
        parseBody(runCatching { response.peekBody(PEEK_BYTES).string() }.getOrNull()).code

    internal fun parseBody(raw: String?): ApiError {
        val root = raw?.takeIf { it.isNotBlank() }
            ?.let { runCatching { json.parseToJsonElement(it) }.getOrNull() } as? JsonObject
            ?: return ApiError(ErrorKind.Unknown)
        return when (val error = root["error"]) {
            is JsonObject -> ApiError(
                kind = ErrorKind.Unknown,
                code = error.string("code"),
                message = error.string("message"),
                ruleId = error.string("rule_id"),
                fieldErrors = error.stringMap("fields"),
                meta = error.stringMap("meta"),
            )
            is JsonPrimitive -> ApiError(
                kind = ErrorKind.Unknown,
                code = root.string("code"),
                message = root.string("message"),
                ruleId = root.string("ruleId"),
                fieldErrors = root.stringMap("fieldErrors"),
                meta = root.stringMap("meta"),
            )
            else -> ApiError(ErrorKind.Unknown)
        }
    }

    private fun JsonObject.string(key: String): String? =
        (this[key] as? JsonPrimitive)?.takeIf { it.isString }?.content?.takeIf { it.isNotBlank() }

    private fun JsonObject.stringMap(key: String): Map<String, String> =
        (this[key] as? JsonObject)?.mapValues { (_, value) -> (value as? JsonPrimitive)?.content ?: value.toString() }
            ?: emptyMap()

    companion object {
        private const val PEEK_BYTES = 64L * 1024

        fun kindFor(status: Int): ErrorKind = when (status) {
            400, 422 -> ErrorKind.Validation
            401 -> ErrorKind.Unauthorized
            403 -> ErrorKind.Forbidden
            404 -> ErrorKind.NotFound
            409 -> ErrorKind.Conflict
            429 -> ErrorKind.RateLimited
            in 500..599 -> ErrorKind.Server
            else -> ErrorKind.Unknown
        }
    }
}
