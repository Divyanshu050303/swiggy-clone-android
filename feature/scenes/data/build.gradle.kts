plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.scenes.data"
}

dependencies {
    implementation(projects.feature.scenes.api)
}
