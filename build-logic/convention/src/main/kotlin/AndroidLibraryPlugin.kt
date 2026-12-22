import com.android.build.api.dsl.LibraryExtension
import com.swiggyclone.buildlogic.SwiggySdk
import com.swiggyclone.buildlogic.configureKotlinAndroid
import com.swiggyclone.buildlogic.libs
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidLibraryPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "com.android.library")
            extensions.configure<LibraryExtension> {
                configureKotlinAndroid(this)
                testOptions.targetSdk = SwiggySdk.TARGET
                lint.targetSdk = SwiggySdk.TARGET
                defaultConfig.testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                testOptions.animationsDisabled = true

                resourcePrefix = path.split(Regex("\\W")).drop(1).distinct()
                    .joinToString(separator = "_").lowercase() + "_"
            }
            dependencies {
                "testImplementation"(libs.findLibrary("junit").get())
                "testImplementation"(libs.findLibrary("mockk").get())
                "testImplementation"(libs.findLibrary("turbine").get())
                "testImplementation"(libs.findLibrary("kotlinx.coroutines.test").get())
                "implementation"(libs.findLibrary("androidx.tracing.ktx").get())
            }
        }
    }
}
