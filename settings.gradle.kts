pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "MediTrac"
include(
    ":app",
    ":core-common",
    ":core-ui",
    ":core-designsystem",
    ":core-database",
    ":core-notifications",
    ":core-scheduling",
    ":data-drugcatalog",
    ":feature-dashboard",
    ":feature-medication-list",
    ":feature-medication-detail",
    ":feature-add-medication",
    ":feature-scan",
    ":feature-schedule-editor",
    ":feature-history",
    ":feature-settings",
)
