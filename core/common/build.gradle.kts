plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.swiggy.android.hilt)
}

android {
    namespace = "com.swiggyclone.core.common"
}

dependencies {
    implementation(libs.kotlinx.coroutines.android)
}
