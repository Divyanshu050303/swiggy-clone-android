plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.dineout.ui"
}

dependencies {
    implementation(projects.feature.dineout.api)
}
