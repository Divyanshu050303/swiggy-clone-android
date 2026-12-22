plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.restaurant.data"
}

dependencies {
    implementation(projects.feature.restaurant.api)
}
