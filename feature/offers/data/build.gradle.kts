plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.offers.data"
}

dependencies {
    implementation(projects.feature.offers.api)
}
