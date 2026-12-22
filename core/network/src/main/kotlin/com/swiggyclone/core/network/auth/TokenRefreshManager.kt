package com.swiggyclone.core.network.auth

import com.swiggyclone.core.network.client.NetworkConfig
import com.swiggyclone.core.network.config.ApiEndpoints
import com.swiggyclone.core.network.di.BARE_HTTP_CLIENT
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import javax.inject.Inject
import javax.inject.Named
import javax.inject.Singleton

@Singleton
class TokenRefreshManager @Inject constructor(
    private val tokens: TokenProvider,
    private val json: Json,
    private val config: NetworkConfig,
    @Named(BARE_HTTP_CLIENT) private val bareClient: dagger.Lazy<OkHttpClient>,
) {
    private val lock = Any()

    fun freshToken(staleToken: String?): String? = synchronized(lock) {
        val current = tokens.accessToken()
        if (current != null && current != staleToken) return current
        val refreshed = refresh() ?: return null
        tokens.onTokenRefreshed(refreshed)
        refreshed
    }

    private fun refresh(): String? {
        val refreshToken = tokens.refreshToken() ?: return null
        val body = json.encodeToString(RefreshRequestDto.serializer(), RefreshRequestDto(refreshToken, ApiEndpoints.AUTH_APP_ID))
            .toRequestBody(JSON_MEDIA_TYPE)
        val request = Request.Builder().url(config.baseUrl + ApiEndpoints.Auth.REFRESH).post(body).build()
        return runCatching {
            bareClient.get().newCall(request).execute().use { response ->
                val raw = response.body?.string()
                if (!response.isSuccessful || raw == null) return@use null
                json.decodeFromString(RefreshResponseDto.serializer(), raw).accessToken.takeIf { it.isNotBlank() }
            }
        }.getOrNull()
    }

    private companion object {
        val JSON_MEDIA_TYPE = "application/json".toMediaType()
    }
}

@Serializable
private data class RefreshRequestDto(val refreshToken: String, val app: String)

@Serializable
private data class RefreshResponseDto(
    val accessToken: String = "",
    val tokenType: String? = null,
    val expiresIn: Int? = null,
)
