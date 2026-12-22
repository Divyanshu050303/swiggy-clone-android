plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.swiggy.android.hilt)
}

android {
    namespace = "com.swiggyclone.core.testing"
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.core.model)
    implementation(libs.hilt.android.testing)
    implementation(libs.junit)
    implementation(libs.kotlinx.coroutines.test)
    implementation(libs.mockk)
    implementation(libs.turbine)
    implementation(libs.androidx.test.runner)
}
