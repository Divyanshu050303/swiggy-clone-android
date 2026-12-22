package com.swiggyclone.core.network.result

import com.swiggyclone.core.common.result.AppResult
import com.swiggyclone.core.network.error.ApiError
import com.swiggyclone.core.network.error.ErrorMapper
import kotlinx.coroutines.CancellationException

sealed interface NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>
    data class Failure(val error: ApiError) : NetworkResult<Nothing>
}

suspend fun <T> safeApiCall(errorMapper: ErrorMapper, call: suspend () -> T): NetworkResult<T> = try {
    NetworkResult.Success(call())
} catch (e: CancellationException) {
    throw e
} catch (t: Throwable) {
    NetworkResult.Failure(errorMapper.map(t))
}

fun <T> NetworkResult<T>.toAppResult(): AppResult<T> = when (this) {
    is NetworkResult.Success -> AppResult.Success(data)
    is NetworkResult.Failure -> AppResult.Failure(error.toAppError())
}
