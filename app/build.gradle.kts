import java.util.Properties

plugins {
    alias(libs.plugins.swiggy.android.application)
    alias(libs.plugins.swiggy.android.compose)
    alias(libs.plugins.swiggy.android.firebase)
    alias(libs.plugins.swiggy.android.hilt)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.baselineprofile)
}

val localProps = Properties().apply {
    rootProject.file("local.properties").takeIf { it.exists() }?.inputStream()?.use { load(it) }
}
fun localProp(key: String): String? = localProps.getProperty(key)?.takeIf { it.isNotBlank() }

android {
    namespace = "com.swiggyclone"
    defaultConfig {
        applicationId = "com.swiggyclone.app"
        versionCode = 1
        versionName = "0.1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures {
        buildConfig = true
    }

    flavorDimensions += "env"
    productFlavors {
        create("dev") {
            dimension = "env"
            applicationIdSuffix = ".dev"
            buildConfigField("String", "API_BASE_URL", "\"${localProp("swiggy.devApiUrl") ?: "http://10.0.2.2:3000"}\"")
        }
        create("staging") {
            dimension = "env"
            applicationIdSuffix = ".staging"
            buildConfigField("String", "API_BASE_URL", "\"${localProp("swiggy.stagingApiUrl") ?: "https://api-staging.swiggyclone.example"}\"")
        }
        create("prod") {
            dimension = "env"
            buildConfigField("String", "API_BASE_URL", "\"https://api.swiggyclone.example\"")
        }
    }
    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
        }
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    androidResources {
        localeFilters += setOf("en", "hi")
    }
    packaging {
        resources {
            excludes.add("/META-INF/{AL2.0,LGPL2.1}")
        }
    }
}

dependencies {
    implementation(project(":feature:auth:api"))
    implementation(projects.core.common)
    implementation(projects.core.model)
    implementation(projects.core.designsystem)
    implementation(projects.core.ui)
    implementation(projects.core.network)
    implementation(projects.core.database)
    implementation(projects.core.datastore)
    implementation(projects.core.analytics)
    implementation(projects.core.logging)
    implementation(projects.core.monitoring)
    implementation(projects.core.security)
    implementation(projects.core.config)
    implementation(projects.core.navigation)
    implementation(projects.feature.home.api)
    implementation(projects.feature.auth.api)
    implementation(projects.feature.auth.ui)
    implementation(projects.feature.auth.data)
    implementation(projects.feature.home.ui)
    implementation(projects.feature.home.data)
    implementation(projects.feature.search.ui)
    implementation(projects.feature.search.data)
    implementation(projects.feature.location.ui)
    implementation(projects.feature.location.data)
    implementation(projects.feature.restaurant.ui)
    implementation(projects.feature.restaurant.data)
    implementation(projects.feature.cart.ui)
    implementation(projects.feature.cart.data)
    implementation(projects.feature.checkout.ui)
    implementation(projects.feature.checkout.data)
    implementation(projects.feature.payment.ui)
    implementation(projects.feature.payment.data)
    implementation(projects.feature.tracking.ui)
    implementation(projects.feature.tracking.data)
    implementation(projects.feature.orders.ui)
    implementation(projects.feature.orders.data)
    implementation(projects.feature.support.ui)
    implementation(projects.feature.support.data)
    implementation(projects.feature.instamart.ui)
    implementation(projects.feature.instamart.data)
    implementation(projects.feature.dineout.ui)
    implementation(projects.feature.dineout.data)
    implementation(projects.feature.scenes.ui)
    implementation(projects.feature.scenes.data)
    implementation(projects.feature.one.ui)
    implementation(projects.feature.one.data)
    implementation(projects.feature.bolt.ui)
    implementation(projects.feature.bolt.data)
    implementation(projects.feature.train.ui)
    implementation(projects.feature.train.data)
    implementation(projects.feature.gifting.ui)
    implementation(projects.feature.gifting.data)
    implementation(projects.feature.events.ui)
    implementation(projects.feature.events.data)
    implementation(projects.feature.offers.ui)
    implementation(projects.feature.offers.data)
    implementation(projects.feature.notifications.ui)
    implementation(projects.feature.notifications.data)
    implementation(projects.feature.profile.ui)
    implementation(projects.feature.profile.data)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.runtime.tracing)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.lifecycle.runtimeCompose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.hilt.lifecycle.viewModelCompose)
    implementation(libs.androidx.profileinstaller)
    implementation(libs.androidx.tracing.ktx)
    implementation(libs.androidx.work.ktx)
    implementation(libs.hilt.ext.work)
    implementation(libs.kotlinx.serialization.json)

    testImplementation(projects.core.testing)
    androidTestImplementation(projects.core.testing)
    androidTestImplementation(libs.androidx.compose.ui.test)
    debugImplementation(libs.androidx.compose.ui.testManifest)

    baselineProfile(projects.benchmarks)
}

baselineProfile {
    automaticGenerationDuringBuild = false
    dexLayoutOptimization = true
}
