plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.train.ui"
}

dependencies {
    implementation(projects.feature.train.api)
}
