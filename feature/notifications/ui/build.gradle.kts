plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.notifications.ui"
}

dependencies {
    implementation(projects.feature.notifications.api)
}
