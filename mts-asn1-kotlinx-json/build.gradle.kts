plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
}

dependencies {
    api(project(":mts-asn1-core"))
    api(libs.kotlinx.serialization.json)

    testImplementation(kotlin("test"))
}
