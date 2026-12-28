package com.swiggyclone.core.network.error

import com.swiggyclone.core.common.result.AppError
import com.swiggyclone.core.common.result.ErrorKind

data class ApiError(
    val kind: ErrorKind,
    val status: Int? = null,
    val code: String? = null,

    val message: String? = null,
    val ruleId: String? = null,
    val fieldErrors: Map<String, String> = emptyMap(),
    val meta: Map<String, String> = emptyMap(),
) {

    fun toAppError(): AppError = AppError(
        kind = kind,
        message = message ?: AppError.defaultMessage(kind),
        code = code,
        ruleId = ruleId,
        status = status,
        retryAfterSec = meta["retry_after_sec"]?.toIntOrNull(),
        fieldErrors = fieldErrors,
        meta = meta,
    )
}
