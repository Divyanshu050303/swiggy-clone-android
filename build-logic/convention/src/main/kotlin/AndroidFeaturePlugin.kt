import com.swiggyclone.buildlogic.libs
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.dependencies
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidFeatureApiPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {

            apply(plugin = "swiggy.android.library")
            apply(plugin = "org.jetbrains.kotlin.plugin.serialization")
            dependencies {
                "api"(project(":core:model"))
                "api"(project(":core:navigation"))
                "api"(project(":core:common"))
                "implementation"(libs.findLibrary("javax.inject").get())
                "implementation"(libs.findLibrary("kotlinx.serialization.json").get())
            }
        }
    }
}

class AndroidFeatureDataPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {

            apply(plugin = "swiggy.android.library")
            apply(plugin = "swiggy.android.hilt")
            apply(plugin = "org.jetbrains.kotlin.plugin.serialization")
            dependencies {
                "implementation"(project(":core:common"))
                "implementation"(project(":core:network"))
                "implementation"(project(":core:database"))
                "implementation"(project(":core:datastore"))
                "implementation"(libs.findLibrary("kotlinx.serialization.json").get())
                "implementation"(libs.findLibrary("androidx.paging.runtime").get())
                "testImplementation"(project(":core:testing"))
            }
        }
    }
}

class AndroidFeatureUiPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {

            apply(plugin = "swiggy.android.library")
            apply(plugin = "swiggy.android.compose")
            apply(plugin = "swiggy.android.hilt")
            dependencies {
                "implementation"(project(":core:ui"))
                "implementation"(project(":core:designsystem"))
                "implementation"(project(":core:common"))
                "implementation"(libs.findLibrary("androidx.lifecycle.runtimeCompose").get())
                "implementation"(libs.findLibrary("androidx.lifecycle.viewModelCompose").get())
                "implementation"(libs.findLibrary("androidx.hilt.lifecycle.viewModelCompose").get())
                "implementation"(libs.findLibrary("androidx.navigation.compose").get())
                "implementation"(libs.findLibrary("androidx.paging.compose").get())
                "testImplementation"(project(":core:testing"))
                "androidTestImplementation"(libs.findLibrary("androidx.compose.ui.test").get())
                "debugImplementation"(libs.findLibrary("androidx.compose.ui.testManifest").get())
            }
        }
    }
}
