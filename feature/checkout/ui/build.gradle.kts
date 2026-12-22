plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.checkout.ui"
}

dependencies {
    implementation(projects.feature.checkout.api)
}
