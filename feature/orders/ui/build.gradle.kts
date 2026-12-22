plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.orders.ui"
}

dependencies {
    implementation(projects.feature.orders.api)
}
