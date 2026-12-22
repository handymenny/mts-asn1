plugins { alias(libs.plugins.kotlin.jvm) }

dependencies {
    api(project(":mts-asn1-core"))

    testImplementation(project(":mts-asn1-kotlinx-json"))
    testImplementation(project(":mts-asn1-xml"))
    testImplementation(libs.commons.io)
    testImplementation(libs.jackson.databind)
    testImplementation(libs.json.unit)
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.xmlunit)
    testRuntimeOnly(libs.junit.platform.launcher)
    testRuntimeOnly(libs.slf4j.simple)
}
