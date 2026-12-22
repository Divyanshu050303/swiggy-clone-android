package com.swiggyclone.core.network.auth

import com.swiggyclone.core.security.authentication.SessionEndReason
import com.swiggyclone.core.security.authentication.SessionManager
import javax.inject.Inject
import javax.inject.Singleton

interface TokenProvider {
    fun accessToken(): String?
    fun refreshToken(): String?
    fun onTokenRefreshed(accessToken: String)

    fun onSessionEnded(deactivated: Boolean)
}

@Singleton
class SessionTokenProvider @Inject constructor(
    private val session: SessionManager,
) : TokenProvider {
    override fun accessToken(): String? = session.accessToken()
    override fun refreshToken(): String? = session.refreshToken()
    override fun onTokenRefreshed(accessToken: String) = session.onAccessTokenRefreshed(accessToken)
    override fun onSessionEnded(deactivated: Boolean) =
        session.end(if (deactivated) SessionEndReason.Deactivated else SessionEndReason.Expired)
}
