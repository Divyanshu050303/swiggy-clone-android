plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.events.ui"
}

dependencies {
    implementation(projects.feature.events.api)
}
