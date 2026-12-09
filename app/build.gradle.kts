import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
    jacoco
}

jacoco {
    toolVersion = libs.versions.jacoco.get()
}

apply(from = "$rootDir/jacoco.gradle")


/**
 * Release signing credentials, resolved in this order:
 *  1. Environment variables (CI): SIGNING_STORE_FILE, SIGNING_STORE_PASSWORD,
 *     SIGNING_KEY_ALIAS, SIGNING_KEY_PASSWORD.
 *  2. Local keystore.properties (not versioned): storeFile, storePassword, keyAlias, keyPassword.
 *  3. Nothing: the release is built unsigned (e.g. CI on pull requests, without secrets).
 */
data class SigningCredentials(
    val storeFile: File,
    val storePassword: String,
    val keyAlias: String,
    val keyPassword: String
)

fun loadSigningCredentials(): SigningCredentials? {
    val keystorePropertiesFile = rootProject.file("keystore.properties")
    val properties = Properties().apply {
        if (keystorePropertiesFile.exists()) {
            keystorePropertiesFile.inputStream().use { load(it) }
        }
    }

    fun value(envName: String, propertyName: String): String? =
        System.getenv(envName)?.takeIf { it.isNotBlank() }
            ?: properties.getProperty(propertyName)?.takeIf { it.isNotBlank() }

    val storePath = value("SIGNING_STORE_FILE", "storeFile")
    val storePassword = value("SIGNING_STORE_PASSWORD", "storePassword")
    val keyAlias = value("SIGNING_KEY_ALIAS", "keyAlias")
    val keyPassword = value("SIGNING_KEY_PASSWORD", "keyPassword")
    if (storePath == null || storePassword == null || keyAlias == null || keyPassword == null) {
        logger.lifecycle("Release signing credentials not found: the release will be unsigned.")
        return null
    }

    val storeFile = file(storePath)
    if (!storeFile.exists()) {
        logger.warn("Release keystore not found at '$storePath': the release will be unsigned.")
        return null
    }
    return SigningCredentials(storeFile, storePassword, keyAlias, keyPassword)
}

val signingCredentials = loadSigningCredentials()

/**
 * App version. Locally the defaults below are used; release.yml passes the values computed from
 * the git tag (-PversionName=1.9.0 -PversionCode=10900). A signed release build on CI (CI=true and
 * SIGNING_STORE_FILE set, i.e. release.yml) must never fall back to the defaults.
 */
val versionCodeProperty: String? = providers.gradleProperty("versionCode").orNull
val versionNameProperty: String? = providers.gradleProperty("versionName").orNull
val isCiSignedRelease =
    System.getenv("CI") == "true" && !System.getenv("SIGNING_STORE_FILE").isNullOrBlank()

if (isCiSignedRelease && (versionCodeProperty.isNullOrBlank() || versionNameProperty.isNullOrBlank())) {
    throw GradleException(
        "Release build on CI requires -PversionCode and -PversionName (they come from the git tag in release.yml)"
    )
}

val appVersionCode: Int = versionCodeProperty?.let { raw ->
    raw.toIntOrNull()?.takeIf { it > 0 }
        ?: throw GradleException("Invalid -PversionCode '$raw': it must be a positive integer")
} ?: 10
val appVersionName: String = versionNameProperty ?: "1.8"

android {
    namespace = "com.p4r4d0x.hegemonytaxes"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    signingConfigs {
        if (signingCredentials != null) {
            create("release") {
                storeFile = signingCredentials.storeFile
                storePassword = signingCredentials.storePassword
                keyAlias = signingCredentials.keyAlias
                keyPassword = signingCredentials.keyPassword
            }
        }
    }

    defaultConfig {
        applicationId = "com.p4r4d0x.hegemonytaxes"
        minSdk = 24
        targetSdk = 36
        // Overridable from the command line / CI: -PversionCode=10900 -PversionName=1.9.0
        versionCode = appVersionCode
        versionName = appVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    androidResources {
        localeFilters += listOf("es", "en", "de", "it", "pt")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (signingCredentials != null) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    lint {
        disable += "MutableCollectionMutableState"
        disable += "AutoboxingStateCreation"
        checkReleaseBuilds = false
        abortOnError = false
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)

    //Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)
    debugImplementation(libs.androidx.compose.ui.tooling)

    //Dagger-hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)

    //Coroutines
    implementation(libs.kotlinx.coroutines.core)

    //Unit tests
    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.kotlinx.coroutines.test)

    //Instrumented tests
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.test.runner)
}