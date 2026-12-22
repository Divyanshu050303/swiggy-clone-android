package com.swiggyclone.core.network.client

import kotlinx.serialization.json.Json
import okhttp3.Call
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiClient @Inject constructor(
    config: NetworkConfig,
    json: Json,
    callFactory: dagger.Lazy<Call.Factory>,
) {
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(config.baseUrl)
        .callFactory { request -> callFactory.get().newCall(request) }
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    fun <T> create(service: Class<T>): T = retrofit.create(service)
}
