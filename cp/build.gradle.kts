plugins {
    `java-library`
    `java-test-fixtures`
}

group = "cp"

dependencies {
    runtimeOnly("org.bouncycastle:bcpkix-jdk15on:1.70")
}
