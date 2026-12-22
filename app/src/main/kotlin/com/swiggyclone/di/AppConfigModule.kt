package com.swiggyclone.di

import com.swiggyclone.BuildConfig
import com.swiggyclone.core.config.AppConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppConfigModule {
    @Provides
    @Singleton
    fun appConfig(): AppConfig = AppConfig(
        apiBaseUrl = BuildConfig.API_BASE_URL,
        appVersion = BuildConfig.VERSION_NAME,
        environment = BuildConfig.FLAVOR,
        isDebug = BuildConfig.DEBUG,
    )
}
