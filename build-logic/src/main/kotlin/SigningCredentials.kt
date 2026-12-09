import java.io.File
import java.util.Properties
import org.gradle.api.Project

/**
 * Release signing credentials, resolved in this order:
 *  1. Environment variables (CI): SIGNING_STORE_FILE, SIGNING_STORE_PASSWORD,
 *     SIGNING_KEY_ALIAS, SIGNING_KEY_PASSWORD.
 *  2. Local keystore.properties (not versioned): storeFile, storePassword, keyAlias, keyPassword.
 *  3. Nothing: null, the release is built unsigned (e.g. CI on pull requests, without secrets).
 */
data class SigningCredentials(
    val storeFile: File,
    val storePassword: String,
    val keyAlias: String,
    val keyPassword: String
) {

    companion object {
        fun resolve(project: Project): SigningCredentials? {
            val localProperties = loadKeystoreProperties(project.rootProject.file("keystore.properties"))

            fun value(envName: String, propertyName: String): String? =
                System.getenv(envName)?.takeIf { it.isNotBlank() }
                    ?: localProperties.getProperty(propertyName)?.takeIf { it.isNotBlank() }

            val storePath = value("SIGNING_STORE_FILE", "storeFile")
            val storePassword = value("SIGNING_STORE_PASSWORD", "storePassword")
            val keyAlias = value("SIGNING_KEY_ALIAS", "keyAlias")
            val keyPassword = value("SIGNING_KEY_PASSWORD", "keyPassword")
            if (storePath == null || storePassword == null || keyAlias == null || keyPassword == null) {
                project.logger.lifecycle("Release signing credentials not found: the release will be unsigned.")
                return null
            }

            // Relative paths are resolved from the app module, as before
            val storeFile = project.file(storePath)
            if (!storeFile.exists()) {
                project.logger.warn("Release keystore not found at '$storePath': the release will be unsigned.")
                return null
            }
            return SigningCredentials(storeFile, storePassword, keyAlias, keyPassword)
        }

        private fun loadKeystoreProperties(file: File) = Properties().apply {
            if (file.exists()) file.inputStream().use { load(it) }
        }
    }
}
