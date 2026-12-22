package com.swiggyclone.core.datastore

import com.swiggyclone.core.security.authentication.AuthTokens
import com.swiggyclone.core.security.authentication.StoredSession
import com.swiggyclone.core.security.authentication.TokenStore
import com.swiggyclone.core.security.storage.SecureStorage
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecureTokenStorage @Inject constructor(
    private val secure: SecureStorage,
) : TokenStore {

    private var cache: StoredSession? = null
    private var loaded = false

    @Synchronized
    override fun read(): StoredSession? {
        if (!loaded) {
            cache = load()
            loaded = true
        }
        return cache
    }

    @Synchronized
    override fun write(session: StoredSession) {
        secure.putString(ACCESS_TOKEN, session.tokens.accessToken)
        secure.putString(REFRESH_TOKEN, session.tokens.refreshToken)
        secure.putString(USER_ID, session.userId)
        secure.putString(PHONE, session.phone)
        cache = session
        loaded = true
    }

    @Synchronized
    override fun updateAccessToken(accessToken: String) {
        secure.putString(ACCESS_TOKEN, accessToken)
        cache = read()?.let { it.copy(tokens = it.tokens.copy(accessToken = accessToken)) }
    }

    @Synchronized
    override fun clear() {
        secure.remove(ACCESS_TOKEN, REFRESH_TOKEN, USER_ID, PHONE)
        cache = null
        loaded = true
    }

    private fun load(): StoredSession? {
        val access = secure.getString(ACCESS_TOKEN) ?: return null
        val refresh = secure.getString(REFRESH_TOKEN) ?: return null
        return StoredSession(
            tokens = AuthTokens(accessToken = access, refreshToken = refresh),
            userId = secure.getString(USER_ID).orEmpty(),
            phone = secure.getString(PHONE).orEmpty(),
        )
    }

    private companion object {
        const val ACCESS_TOKEN = "auth.access_token"
        const val REFRESH_TOKEN = "auth.refresh_token"
        const val USER_ID = "auth.user_id"
        const val PHONE = "auth.phone"
    }
}
