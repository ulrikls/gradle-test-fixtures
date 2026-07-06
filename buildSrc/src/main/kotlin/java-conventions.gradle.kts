import org.gradlex.jvm.dependency.conflict.detection.rules.CapabilityDefinition.*

plugins {
    `java-library`
    `java-test-fixtures`
    id("org.gradlex.jvm-dependency-conflict-resolution")
}

jvmDependencyConflicts {
    conflictResolution {
        select(BOUNCYCASTLE_BCPROV, "org.bouncycastle:bcprov-jdk15on")
        select(BOUNCYCASTLE_BCPKIX, "org.bouncycastle:bcpkix-jdk15on")
    }
}

testing {
    suites {
        register<JvmTestSuite>("integrationTest") {
            dependencies {
                runtimeOnly(testFixtures(project(":ms")))
                runtimeOnly(testFixtures(project(":ks")))
            }

            configurations[sources.implementationConfigurationName].extendsFrom(configurations["implementation"])
        }
    }
}
