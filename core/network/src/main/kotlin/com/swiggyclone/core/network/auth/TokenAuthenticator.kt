package com.swiggyclone.core.network.auth

import com.swiggyclone.core.network.config.ApiEndpoints
import com.swiggyclone.core.network.error.ErrorMapper
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenAuthenticator @Inject constructor(
    private val tokens: TokenProvider,
    private val refreshManager: TokenRefreshManager,
    private val errorMapper: ErrorMapper,
) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {
        val request = response.request

        if (ApiEndpoints.isAuthServicePath(request.url.encodedPath)) return null

        if (response.priorResponse != null) return null

        if (errorMapper.peekErrorCode(response) == DEACTIVATED_CODE) {
            tokens.onSessionEnded(deactivated = true)
            return null
        }

        val stale = request.header(AuthInterceptor.AUTHORIZATION)?.removePrefix("Bearer ")
        val fresh = refreshManager.freshToken(stale)
        if (fresh == null) {
            tokens.onSessionEnded(deactivated = false)
            return null
        }
        return request.newBuilder().header(AuthInterceptor.AUTHORIZATION, "Bearer $fresh").build()
    }

    companion object {
        const val DEACTIVATED_CODE = "user_deactivated"
    }
}
