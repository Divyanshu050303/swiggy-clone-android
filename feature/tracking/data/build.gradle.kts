plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.tracking.data"
}

dependencies {
    implementation(projects.feature.tracking.api)
}
