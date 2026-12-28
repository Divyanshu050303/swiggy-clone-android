package com.swiggyclone.core.network.interceptor

import android.os.Build
import com.swiggyclone.core.datastore.UserPreferences
import com.swiggyclone.core.network.client.NetworkConfig
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import java.util.Locale
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HeaderInterceptor @Inject constructor(
    private val config: NetworkConfig,
    private val preferences: UserPreferences,
) : Interceptor {

    private val deviceId: String by lazy { runBlocking { preferences.deviceId() } }

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val builder = request.newBuilder()
            .header(APP_VERSION, config.appVersion)
            .header(OS_VERSION, Build.VERSION.RELEASE.orEmpty())
            .header(PLATFORM, "android")
            .header(DEVICE_ID, deviceId)
            .header(ACCEPT_LANGUAGE, Locale.getDefault().toLanguageTag())

        if (request.header(REQUEST_ID) == null) builder.header(REQUEST_ID, UUID.randomUUID().toString())
        return chain.proceed(builder.build())
    }

    companion object {
        const val REQUEST_ID = "X-Request-Id"
        const val DEVICE_ID = "X-Device-Id"
        const val APP_VERSION = "X-App-Version"
        const val OS_VERSION = "X-OS-Version"
        const val PLATFORM = "X-Platform"
        const val ACCEPT_LANGUAGE = "Accept-Language"
    }
}
