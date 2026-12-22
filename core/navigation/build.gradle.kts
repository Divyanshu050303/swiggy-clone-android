plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.swiggyclone.core.navigation"
}

dependencies {
    implementation(libs.androidx.navigation.compose)
    implementation(libs.kotlinx.serialization.json)
}
