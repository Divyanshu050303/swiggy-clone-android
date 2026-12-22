plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.gifting.ui"
}

dependencies {
    implementation(projects.feature.gifting.api)
}
