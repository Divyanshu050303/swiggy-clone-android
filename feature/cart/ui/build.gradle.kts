plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.cart.ui"
}

dependencies {
    implementation(projects.feature.cart.api)
}
