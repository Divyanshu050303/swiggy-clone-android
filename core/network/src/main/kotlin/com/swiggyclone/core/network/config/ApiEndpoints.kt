package com.swiggyclone.core.network.config

object ApiEndpoints {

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

    fun isAuthServicePath(encodedPath: String): Boolean = encodedPath.contains("/$AUTH_SERVICE")
}
