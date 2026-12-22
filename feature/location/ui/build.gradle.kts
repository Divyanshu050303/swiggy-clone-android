plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.location.ui"
}

dependencies {
    implementation(projects.feature.location.api)
}
