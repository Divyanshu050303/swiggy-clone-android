package com.swiggyclone.core.config

data class AppConfig(

    val apiBaseUrl: String,

    val appVersion: String,

    val environment: String,
    val isDebug: Boolean,
)
