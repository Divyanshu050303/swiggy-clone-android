plugins {
    alias(libs.plugins.swiggy.android.feature.api)
}

android {
    namespace = "com.swiggyclone.feature.auth.api"
}

dependencies {
    implementation(projects.core.security)
}
