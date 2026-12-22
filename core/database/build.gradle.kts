plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.swiggy.android.room)
    alias(libs.plugins.swiggy.android.hilt)
}

android {
    namespace = "com.swiggyclone.core.database"
}

dependencies {
    implementation(projects.core.model)
    implementation(libs.androidx.paging.runtime)
}
