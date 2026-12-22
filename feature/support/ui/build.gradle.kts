plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.support.ui"
}

dependencies {
    implementation(projects.feature.support.api)
}
