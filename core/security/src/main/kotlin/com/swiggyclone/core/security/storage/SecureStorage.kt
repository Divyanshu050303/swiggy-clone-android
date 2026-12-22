package com.swiggyclone.core.security.storage

import android.content.Context
import android.util.Base64
import com.swiggyclone.core.security.keystore.KeystoreManager
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecureStorage @Inject constructor(
    @ApplicationContext context: Context,
    private val keystore: KeystoreManager,
) {
    private val prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    fun getString(key: String): String? = prefs.getString(key, null)?.let { stored ->

        runCatching { String(keystore.decrypt(Base64.decode(stored, Base64.NO_WRAP)), Charsets.UTF_8) }.getOrNull()
    }

    fun putString(key: String, value: String) {
        val encrypted = Base64.encodeToString(keystore.encrypt(value.toByteArray(Charsets.UTF_8)), Base64.NO_WRAP)
        prefs.edit().putString(key, encrypted).apply()
    }

    fun remove(vararg keys: String) {
        prefs.edit().apply { keys.forEach(::remove) }.apply()
    }

    private companion object {
        const val FILE = "swiggyclone_secure"
    }
}
