pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Drimok"
include(":app")

// Core modules
include(":core:common")
include(":core:model")
include(":core:designsystem")
include(":core:domain")
include(":core:data")
include(":core:database")

// Feature modules
include(":feature:home")
include(":feature:agenda")
include(":feature:goals")
include(":feature:history")