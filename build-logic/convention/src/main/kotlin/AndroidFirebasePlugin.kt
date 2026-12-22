import com.swiggyclone.buildlogic.libs
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.dependencies
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidFirebasePlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {

            dependencies {
                "implementation"(platform(libs.findLibrary("firebase-bom").get()))
                "implementation"(libs.findLibrary("firebase.analytics").get())
                "implementation"(libs.findLibrary("firebase.cloud.messaging").get())
                "implementation"(libs.findLibrary("firebase.crashlytics").get())
            }
            if (file("google-services.json").exists()) {
                apply(plugin = "com.google.gms.google-services")
                apply(plugin = "com.google.firebase.crashlytics")
            }
        }
    }
}
