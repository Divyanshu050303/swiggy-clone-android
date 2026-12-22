import com.android.build.api.dsl.TestExtension
import com.swiggyclone.buildlogic.SwiggySdk
import com.swiggyclone.buildlogic.configureKotlinAndroid
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidTestPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {

            apply(plugin = "com.android.test")
            extensions.configure<TestExtension> {
                configureKotlinAndroid(this)
                defaultConfig.targetSdk = SwiggySdk.TARGET
            }
        }
    }
}
