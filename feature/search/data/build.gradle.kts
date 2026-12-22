plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.search.data"
}

dependencies {
    implementation(projects.feature.search.api)
}
