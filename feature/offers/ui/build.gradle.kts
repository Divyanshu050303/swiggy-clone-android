plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.offers.ui"
}

dependencies {
    implementation(projects.feature.offers.api)
}
