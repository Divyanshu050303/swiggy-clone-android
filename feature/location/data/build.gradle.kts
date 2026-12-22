plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.location.data"
}

dependencies {
    implementation(projects.feature.location.api)
}
