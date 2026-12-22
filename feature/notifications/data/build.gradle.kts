plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.notifications.data"
}

dependencies {
    implementation(projects.feature.notifications.api)
}
