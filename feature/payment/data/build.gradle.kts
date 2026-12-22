plugins {
    alias(libs.plugins.swiggy.android.feature.data)
}

android {
    namespace = "com.swiggyclone.feature.payment.data"
}

dependencies {
    implementation(projects.feature.payment.api)
}
