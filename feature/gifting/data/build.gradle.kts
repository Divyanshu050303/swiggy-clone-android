plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.gifting.data"
}

dependencies {
    implementation(projects.feature.gifting.api)
}
