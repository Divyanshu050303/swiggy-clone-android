plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.swiggy.android.hilt)
}

android {
    namespace = "com.swiggyclone.core.security"
}

dependencies {
    implementation(projects.core.config)
    implementation(projects.core.model)
    implementation(libs.kotlinx.coroutines.android)
}
