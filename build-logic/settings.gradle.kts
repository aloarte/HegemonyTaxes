// Included build with the project's own Gradle convention plugins.
// It reuses the app's version catalog so AGP versions are declared in one place only.
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
}

rootProject.name = "build-logic"
