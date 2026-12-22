plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.swiggy.android.hilt)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.swiggyclone.core.network"
}

dependencies {

    api(libs.retrofit.core)
    api(libs.retrofit.kotlin.serialization)
    api(libs.okhttp.core)
    api(libs.kotlinx.serialization.json)
    implementation(libs.okhttp.logging)
    implementation(projects.core.common)
    implementation(projects.core.config)
    implementation(projects.core.datastore)
    implementation(projects.core.security)
    implementation(libs.kotlinx.coroutines.android)

    testImplementation(libs.okhttp.mockwebserver)
}
