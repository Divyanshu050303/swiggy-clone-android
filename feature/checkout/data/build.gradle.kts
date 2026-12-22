plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.checkout.data"
}

dependencies {
    implementation(projects.feature.checkout.api)
}
