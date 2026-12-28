package com.swiggyclone.core.common.result

enum class ErrorKind { Offline, Timeout, Unauthorized, Forbidden, NotFound, Conflict, Validation, RateLimited, Server, Unknown }

data class AppError(
    val kind: ErrorKind,
    val message: String,

    val code: String? = null,

    val ruleId: String? = null,
    val status: Int? = null,

    val retryAfterSec: Int? = null,
    val fieldErrors: Map<String, String> = emptyMap(),
    val meta: Map<String, String> = emptyMap(),
) {

    val isRetryable: Boolean
        get() = kind == ErrorKind.Offline || kind == ErrorKind.Timeout || kind == ErrorKind.Server

    companion object {

        fun defaultMessage(kind: ErrorKind): String = when (kind) {
            ErrorKind.Offline -> "You're offline. Check your connection and try again."
            ErrorKind.Timeout -> "Couldn't load. Check your connection."
            ErrorKind.Unauthorized -> "Your session has ended. Log in again."
            ErrorKind.Forbidden -> "You don't have access to this."
            ErrorKind.NotFound -> "This item no longer exists."
            ErrorKind.Conflict -> "This changed in the meantime. Refresh and try again."
            ErrorKind.Validation -> "Check the highlighted fields and try again."
            ErrorKind.RateLimited -> "Too many attempts. Try again later."
            ErrorKind.Server -> "Something went wrong on our side. Try again."
            ErrorKind.Unknown -> "Something went wrong. Try again."
        }

        fun rule(message: String, code: String? = null, ruleId: String? = null) =
            AppError(ErrorKind.Validation, message, code = code, ruleId = ruleId)
    }
}
