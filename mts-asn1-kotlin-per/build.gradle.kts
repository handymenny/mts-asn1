plugins { alias(libs.plugins.kotlin.jvm) }

dependencies {
    api(project(":mts-asn1-core"))

    testImplementation(kotlin("test"))
    testImplementation(project(":mts-asn1-kotlinx-json"))
    testImplementation(project(":mts-asn1-xml"))
    testImplementation(libs.jackson.databind)
    testImplementation(libs.json.unit)
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.xmlunit)
    testRuntimeOnly(libs.junit.platform.launcher)
    testRuntimeOnly(libs.slf4j.simple)
    testImplementation(libs.commons.codec)
    testImplementation(libs.commons.io)
}
