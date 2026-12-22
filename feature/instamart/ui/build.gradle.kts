plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.instamart.ui"
}

dependencies {
    implementation(projects.feature.instamart.api)
}
