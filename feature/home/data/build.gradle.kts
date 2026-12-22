plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.home.data"
}

dependencies {
    implementation(projects.feature.home.api)
}
