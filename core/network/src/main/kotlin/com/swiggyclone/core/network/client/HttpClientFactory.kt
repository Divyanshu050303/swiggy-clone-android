package com.swiggyclone.core.network.client

import okhttp3.Authenticator
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

object HttpClientFactory {
    fun create(
        config: NetworkConfig,
        interceptors: List<Interceptor>,
        authenticator: Authenticator? = null,
    ): OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(config.connectTimeoutSec, TimeUnit.SECONDS)
        .readTimeout(config.readTimeoutSec, TimeUnit.SECONDS)
        .writeTimeout(config.readTimeoutSec, TimeUnit.SECONDS)
        .apply {
            interceptors.forEach(::addInterceptor)
            authenticator?.let(::authenticator)
        }
        .build()
}
