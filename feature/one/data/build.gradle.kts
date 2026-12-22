plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.one.data"
}

dependencies {
    implementation(projects.feature.one.api)
}
