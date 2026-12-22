package com.swiggyclone.core.network.auth

import com.swiggyclone.core.network.config.ApiEndpoints
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthInterceptor @Inject constructor(
    private val tokens: TokenProvider,
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        if (ApiEndpoints.isAuthServicePath(request.url.encodedPath) || request.header(AUTHORIZATION) != null) {
            return chain.proceed(request)
        }
        val token = tokens.accessToken() ?: return chain.proceed(request)
        return chain.proceed(request.newBuilder().header(AUTHORIZATION, "Bearer $token").build())
    }

    companion object {
        const val AUTHORIZATION = "Authorization"
    }
}
