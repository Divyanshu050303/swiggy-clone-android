plugins {
    alias(libs.plugins.swiggy.android.feature.ui)
}

android {
    namespace = "com.swiggyclone.feature.payment.ui"
}

dependencies {
    implementation(projects.feature.payment.api)
}
