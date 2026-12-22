plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.one.ui"
}

dependencies {
    implementation(projects.feature.one.api)
}
