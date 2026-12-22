plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.events.data"
}

dependencies {
    implementation(projects.feature.events.api)
}
