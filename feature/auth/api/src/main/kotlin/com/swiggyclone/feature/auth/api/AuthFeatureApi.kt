package com.swiggyclone.feature.auth.api

import kotlinx.serialization.Serializable

@Serializable
data object SplashRoute

@Serializable
data object LocationAccessRoute

@Serializable
data object LoginRoute

@Serializable
data class OtpRoute(val phone: String)
