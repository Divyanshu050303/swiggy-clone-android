plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.orders.data"
}

dependencies {
    implementation(projects.feature.orders.api)
}
