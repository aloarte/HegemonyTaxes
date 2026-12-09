import org.gradle.api.GradleException
import org.gradle.api.Project

/** versionCode / versionName passed from the command line (-PversionCode, -PversionName). */
data class AppVersionOverride(val code: Int, val name: String) {

    companion object {
        private const val MISSING_ON_CI =
            "Release build on CI requires -PversionCode and -PversionName (they come from the git tag in release.yml)"

        /** Returns null when no override is given, so the defaults of `defaultConfig` are used. */
        fun resolve(project: Project): AppVersionOverride? {
            val code = project.providers.gradleProperty("versionCode").orNull?.takeIf { it.isNotBlank() }
            val name = project.providers.gradleProperty("versionName").orNull?.takeIf { it.isNotBlank() }

            // A signed release on CI (release.yml) must never fall back to the local defaults
            val isCiSignedRelease = System.getenv("CI") == "true" &&
                !System.getenv("SIGNING_STORE_FILE").isNullOrBlank()
            if (isCiSignedRelease && (code == null || name == null)) {
                throw GradleException(MISSING_ON_CI)
            }
            if (code == null && name == null) return null
            if (code == null || name == null) {
                throw GradleException("-PversionCode and -PversionName must be given together")
            }

            val versionCode = code.toIntOrNull()?.takeIf { it > 0 }
                ?: throw GradleException("Invalid -PversionCode '$code': it must be a positive integer")
            return AppVersionOverride(versionCode, name)
        }
    }
}
