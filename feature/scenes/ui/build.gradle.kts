plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.scenes.ui"
}

dependencies {
    implementation(projects.feature.scenes.api)
}
