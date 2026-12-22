package com.swiggyclone.core.network.serialization

import kotlinx.serialization.json.Json

object JsonConfig {
    val default: Json = Json {

        ignoreUnknownKeys = true

        explicitNulls = false

        coerceInputValues = true
    }
}
