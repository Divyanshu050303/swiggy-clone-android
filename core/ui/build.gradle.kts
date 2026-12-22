plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.swiggy.android.compose)
}

android {
    namespace = "com.swiggyclone.core.ui"
}

dependencies {
    implementation(projects.core.designsystem)
    implementation(projects.core.model)
    implementation(libs.androidx.compose.material3)
}
