import com.swiggyclone.buildlogic.configureKotlinJvm
import com.swiggyclone.buildlogic.libs
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.dependencies
import org.gradle.api.Plugin
import org.gradle.api.Project

class JvmLibraryPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "org.jetbrains.kotlin.jvm")
            configureKotlinJvm()
            dependencies { "testImplementation"(libs.findLibrary("junit").get()) }
        }
    }
}
