plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.bolt.ui"
}

dependencies {
    implementation(projects.feature.bolt.api)
}
