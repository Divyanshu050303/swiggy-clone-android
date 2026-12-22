plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.instamart.data"
}

dependencies {
    implementation(projects.feature.instamart.api)
}
