package com.swiggyclone.core.network.error

class NetworkException(val error: ApiError, cause: Throwable? = null) :
    Exception(error.message ?: error.kind.name, cause)
