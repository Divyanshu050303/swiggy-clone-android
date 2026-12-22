plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.swiggy.android.hilt)
}

android {
    namespace = "com.swiggyclone.core.datastore"
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.core.security)
    implementation(libs.androidx.dataStore.preferences)
    implementation(libs.kotlinx.coroutines.android)
}
