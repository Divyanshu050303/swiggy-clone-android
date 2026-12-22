plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.bolt.data"
}

dependencies {
    implementation(projects.feature.bolt.api)
}
