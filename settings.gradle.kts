rootProject.name = "reproducer-project"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

includeBuild("cp")

include(
    "ks",
    "ms",
    "at",
    "ac",
    "mc",
)
