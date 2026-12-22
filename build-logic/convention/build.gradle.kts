import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "com.swiggyclone.buildlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
    compileOnly(libs.room.gradlePlugin)
    compileOnly(libs.firebase.crashlytics.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "swiggy.android.application"
            implementationClass = "AndroidApplicationPlugin"
        }
        register("androidLibrary") {
            id = "swiggy.android.library"
            implementationClass = "AndroidLibraryPlugin"
        }
        register("androidCompose") {
            id = "swiggy.android.compose"
            implementationClass = "AndroidComposePlugin"
        }
        register("androidFeatureApi") {
            id = "swiggy.android.feature.api"
            implementationClass = "AndroidFeatureApiPlugin"
        }
        register("androidFeatureData") {
            id = "swiggy.android.feature.data"
            implementationClass = "AndroidFeatureDataPlugin"
        }
        register("androidFeatureUi") {
            id = "swiggy.android.feature.ui"
            implementationClass = "AndroidFeatureUiPlugin"
        }
        register("androidHilt") {
            id = "swiggy.android.hilt"
            implementationClass = "AndroidHiltPlugin"
        }
        register("androidTest") {
            id = "swiggy.android.test"
            implementationClass = "AndroidTestPlugin"
        }
        register("androidRoom") {
            id = "swiggy.android.room"
            implementationClass = "AndroidRoomPlugin"
        }
        register("androidFirebase") {
            id = "swiggy.android.firebase"
            implementationClass = "AndroidFirebasePlugin"
        }
        register("jvmLibrary") {
            id = "swiggy.jvm.library"
            implementationClass = "JvmLibraryPlugin"
        }
    }
}
