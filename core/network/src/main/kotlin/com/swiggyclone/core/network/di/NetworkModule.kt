package com.swiggyclone.core.network.di

import com.swiggyclone.core.config.AppConfig
import com.swiggyclone.core.network.auth.AuthInterceptor
import com.swiggyclone.core.network.auth.SessionTokenProvider
import com.swiggyclone.core.network.auth.TokenAuthenticator
import com.swiggyclone.core.network.auth.TokenProvider
import com.swiggyclone.core.network.client.HttpClientFactory
import com.swiggyclone.core.network.client.NetworkConfig
import com.swiggyclone.core.network.connectivity.AndroidConnectivityObserver
import com.swiggyclone.core.network.connectivity.ConnectivityObserver
import com.swiggyclone.core.network.interceptor.HeaderInterceptor
import com.swiggyclone.core.network.interceptor.LoggingInterceptor
import com.swiggyclone.core.network.serialization.JsonConfig
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.Call
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import javax.inject.Named
import javax.inject.Singleton

const val BARE_HTTP_CLIENT = "bareHttpClient"

@Module
@InstallIn(SingletonComponent::class)
internal object NetworkModule {

    @Provides
    @Singleton
    fun json(): Json = JsonConfig.default

    @Provides
    @Singleton
    fun networkConfig(appConfig: AppConfig): NetworkConfig = NetworkConfig.from(appConfig)

    @Provides
    @Singleton
    fun logging(config: NetworkConfig): HttpLoggingInterceptor = LoggingInterceptor.create(enabled = config.isDebug)

    @Provides
    @Singleton
    @Named(BARE_HTTP_CLIENT)
    fun bareClient(config: NetworkConfig, headers: HeaderInterceptor, logging: HttpLoggingInterceptor): OkHttpClient =
        HttpClientFactory.create(config, listOf(headers, logging))

    @Provides
    @Singleton
    fun callFactory(
        config: NetworkConfig,
        headers: HeaderInterceptor,
        auth: AuthInterceptor,
        logging: HttpLoggingInterceptor,
        authenticator: TokenAuthenticator,
    ): Call.Factory = HttpClientFactory.create(config, listOf(headers, auth, logging), authenticator)
}

@Module
@InstallIn(SingletonComponent::class)
internal abstract class NetworkBindings {
    @Binds
    abstract fun tokenProvider(impl: SessionTokenProvider): TokenProvider

    @Binds
    abstract fun connectivityObserver(impl: AndroidConnectivityObserver): ConnectivityObserver
}
