plugins { alias(libs.plugins.kotlin.jvm) }

dependencies {
    api(project(":mts-asn1-core"))
    api(libs.kotlinx.serialization.json)
}
