package com.swiggyclone.core.network.client

import com.swiggyclone.core.config.AppConfig
import com.swiggyclone.core.network.config.ApiEnvironment

data class NetworkConfig(

    val baseUrl: String,
    val appVersion: String,
    val environment: ApiEnvironment,
    val isDebug: Boolean,
    val connectTimeoutSec: Long = 15,
    val readTimeoutSec: Long = 30,
) {
    companion object {
        fun from(config: AppConfig) = NetworkConfig(
            baseUrl = config.apiBaseUrl.trimEnd('/') + "/",
            appVersion = config.appVersion,
            environment = ApiEnvironment.from(config.environment),
            isDebug = config.isDebug,
        )
    }
}
