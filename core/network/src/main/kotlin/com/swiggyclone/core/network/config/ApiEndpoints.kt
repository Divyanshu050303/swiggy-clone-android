package com.swiggyclone.core.network.config

/**
 * Every API path, relative to `NetworkConfig.baseUrl` and without a leading slash.
 * Placeholder paths for the learning backend; replace when a real API exists.
 */
object ApiEndpoints {

    /** Client id sent with a token refresh. */
    const val AUTH_APP_ID = "swiggy-clone-android"

    private const val AUTH_SERVICE = "auth/"
    private const val API = "api/"

    object Auth {
        const val SEND_OTP = AUTH_SERVICE + "otp/request"
        const val VERIFY_OTP = AUTH_SERVICE + "otp/verify"
        const val REFRESH = AUTH_SERVICE + "refresh"
        const val LOGOUT = AUTH_SERVICE + "logout"
    }

    object Home {
        const val FEED = API + "v1/home/feed"
    }

    /** Auth calls never carry a Bearer token and are never retried by the authenticator. */
    fun isAuthServicePath(encodedPath: String): Boolean = encodedPath.contains("/$AUTH_SERVICE")
}
