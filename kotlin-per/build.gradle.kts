plugins { alias(libs.plugins.kotlin.jvm) }

dependencies {
    api(project(":core"))

    testImplementation(project(":kotlinx-json"))
    testImplementation(project(":xml"))
    testImplementation(libs.commons.io)
    testImplementation(libs.jackson.databind)
    testImplementation(libs.json.unit)
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.xmlunit)
    testRuntimeOnly(libs.junit.platform.launcher)
    testRuntimeOnly(libs.slf4j.simple)
}
