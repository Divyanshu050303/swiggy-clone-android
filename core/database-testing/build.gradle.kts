plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.swiggy.android.hilt)
}

android {
    namespace = "com.swiggyclone.core.databasetesting"
}

dependencies {
    implementation(projects.core.database)
    implementation(libs.hilt.android.testing)
    implementation(libs.room.testing)
}
