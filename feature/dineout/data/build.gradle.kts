plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.dineout.data"
}

dependencies {
    implementation(projects.feature.dineout.api)
}
