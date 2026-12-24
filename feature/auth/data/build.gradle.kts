plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.auth.data"
}

dependencies {
    implementation(projects.feature.auth.api)
    implementation(projects.core.security)
}
