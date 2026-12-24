plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.auth.ui"
}

dependencies {
    implementation(projects.feature.auth.api)
    implementation(projects.core.security)
    implementation(libs.androidx.activity.compose)
}
