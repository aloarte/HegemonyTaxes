import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.variant.ApplicationAndroidComponentsExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType

/**
 * Release setup for the app module (apply it after com.android.application):
 *
 * - Version: the versionCode / versionName written in `defaultConfig` are the local defaults.
 *   release.yml overrides them with the values computed from the git tag
 *   (-PversionName=1.9.0 -PversionCode=10900). A signed release on CI must receive both.
 *
 * - Signing: the release build type is signed with the credentials found in the environment
 *   (CI) or in the local keystore.properties. Without credentials the release is left unsigned.
 */
class AndroidReleaseConventionPlugin : Plugin<Project> {

    override fun apply(project: Project) {
        val version = AppVersionOverride.resolve(project)
        val signing = SigningCredentials.resolve(project)

        project.extensions.getByType<ApplicationAndroidComponentsExtension>().finalizeDsl { android ->
            android.applyVersion(version)
            android.applySigning(signing)
        }
    }

    private fun ApplicationExtension.applyVersion(version: AppVersionOverride?) {
        if (version == null) return
        defaultConfig.versionCode = version.code
        defaultConfig.versionName = version.name
    }

    private fun ApplicationExtension.applySigning(credentials: SigningCredentials?) {
        if (credentials == null) return
        val release = signingConfigs.create("release") {
            storeFile = credentials.storeFile
            storePassword = credentials.storePassword
            keyAlias = credentials.keyAlias
            keyPassword = credentials.keyPassword
        }
        buildTypes.getByName("release").signingConfig = release
    }
}
