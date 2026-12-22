plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.swiggy.android.hilt)
}

android {
    namespace = "com.swiggyclone.core.analytics"
}

dependencies {
    implementation(projects.core.common)
}
