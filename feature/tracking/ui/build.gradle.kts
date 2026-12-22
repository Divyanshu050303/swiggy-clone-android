plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.tracking.ui"
}

dependencies {
    implementation(projects.feature.tracking.api)
}
