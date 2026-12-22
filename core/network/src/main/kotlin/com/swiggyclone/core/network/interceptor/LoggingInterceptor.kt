package com.swiggyclone.core.network.interceptor

import okhttp3.logging.HttpLoggingInterceptor

object LoggingInterceptor {
    fun create(enabled: Boolean): HttpLoggingInterceptor = HttpLoggingInterceptor().apply {
        level = if (enabled) HttpLoggingInterceptor.Level.BODY else HttpLoggingInterceptor.Level.NONE
        redactHeader("Authorization")
    }
}
