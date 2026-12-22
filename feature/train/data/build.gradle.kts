plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.train.data"
}

dependencies {
    implementation(projects.feature.train.api)
}
