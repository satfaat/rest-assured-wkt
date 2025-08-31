plugins {
    alias(libs.plugins.kotlinJvm)
    alias(dataLibs.plugins.kotlin.serialization)
}

group = "dev.faat"
version = "1.0-SNAPSHOT"

dependencies {
    testImplementation(kotlin("test"))

    implementation(testLibs.bundles.rest.assured)
    implementation(dataLibs.kotlinx.serialization.json)
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}