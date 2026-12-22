plugins {
    alias(libs.plugins.swiggy.android.library)
    alias(libs.plugins.swiggy.android.hilt)
}

android {
    namespace = "com.swiggyclone.core.sync"
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.core.network)
    implementation(projects.core.database)
    implementation(libs.androidx.work.ktx)
    implementation(libs.hilt.ext.work)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.cloud.messaging)
    ksp(libs.hilt.ext.compiler)
}
