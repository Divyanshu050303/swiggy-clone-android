plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.support.data"
}

dependencies {
    implementation(projects.feature.support.api)
}
