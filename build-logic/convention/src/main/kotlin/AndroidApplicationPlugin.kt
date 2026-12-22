import com.android.build.api.dsl.ApplicationExtension
import com.swiggyclone.buildlogic.SwiggySdk
import com.swiggyclone.buildlogic.configureKotlinAndroid
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidApplicationPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "com.android.application")
            extensions.configure<ApplicationExtension> {
                configureKotlinAndroid(this)
                defaultConfig.targetSdk = SwiggySdk.TARGET
                testOptions.animationsDisabled = true
            }
        }
    }
}
