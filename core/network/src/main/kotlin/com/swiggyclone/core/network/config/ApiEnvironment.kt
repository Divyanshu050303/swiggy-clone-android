package com.swiggyclone.core.network.config

enum class ApiEnvironment(val key: String) {
    Dev("dev"),
    Staging("staging"),
    Prod("prod"),
    ;

    val allowsCleartext: Boolean get() = this == Dev

    companion object {
        fun from(key: String): ApiEnvironment = entries.firstOrNull { it.key == key } ?: Prod
    }
}
