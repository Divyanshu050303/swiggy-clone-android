package com.swiggyclone.core.security.authentication

import com.swiggyclone.core.model.UserSession
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

data class AuthTokens(val accessToken: String, val refreshToken: String)

data class StoredSession(val tokens: AuthTokens, val userId: String, val phone: String)

interface TokenStore {
    fun read(): StoredSession?
    fun write(session: StoredSession)
    fun updateAccessToken(accessToken: String)
    fun clear()
}

sealed interface SessionState {
    data object Unknown : SessionState
    data object SignedOut : SessionState
    data class SignedIn(val session: UserSession) : SessionState
}

enum class SessionEndReason { LoggedOut, Expired, Deactivated }

@Singleton
class SessionManager @Inject constructor(
    private val store: TokenStore,
) {
    private val _state = MutableStateFlow<SessionState>(SessionState.Unknown)
    val state: StateFlow<SessionState> = _state.asStateFlow()

    private val _ended = MutableSharedFlow<SessionEndReason>(extraBufferCapacity = 1)
    val ended: SharedFlow<SessionEndReason> = _ended.asSharedFlow()

    fun restore(): SessionState {
        val stored = store.read()
        val next = if (stored == null) SessionState.SignedOut else SessionState.SignedIn(stored.toUser())
        _state.value = next
        return next
    }

    fun start(tokens: AuthTokens, userId: String, phone: String) {
        val stored = StoredSession(tokens, userId, phone)
        store.write(stored)
        _state.value = SessionState.SignedIn(stored.toUser())
    }

    fun accessToken(): String? = store.read()?.tokens?.accessToken
    fun refreshToken(): String? = store.read()?.tokens?.refreshToken
    fun onAccessTokenRefreshed(accessToken: String) = store.updateAccessToken(accessToken)

    fun end(reason: SessionEndReason) {
        store.clear()
        _state.value = SessionState.SignedOut
        _ended.tryEmit(reason)
    }

    private fun StoredSession.toUser() = UserSession(userId = userId, phone = phone)
}
