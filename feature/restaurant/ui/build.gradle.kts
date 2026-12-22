plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.restaurant.ui"
}

dependencies {
    implementation(projects.feature.restaurant.api)
}
