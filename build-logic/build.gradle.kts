plugins {
    `kotlin-dsl`
}

dependencies {
    // Provided at runtime by the AGP plugin already applied in :app
    compileOnly(libs.android.gradle.api)
}

gradlePlugin {
    plugins {
        register("androidRelease") {
            id = "hegemony.android.release"
            implementationClass = "AndroidReleaseConventionPlugin"
        }
    }
}
