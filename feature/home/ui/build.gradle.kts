plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.home.ui"
}

dependencies {
    implementation(projects.feature.home.api)
}
