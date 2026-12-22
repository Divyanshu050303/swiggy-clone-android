plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.search.ui"
}

dependencies {
    implementation(projects.feature.search.api)
}
