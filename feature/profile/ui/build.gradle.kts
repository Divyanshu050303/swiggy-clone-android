plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.profile.ui"
}

dependencies {
    implementation(projects.feature.profile.api)
}
