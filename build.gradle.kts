plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}

// JitPack passes its own group and version
val publishGroup = providers.gradleProperty("group").getOrElse("io.github.ericsson-mts")
val publishVersion = providers.gradleProperty("version").getOrElse("master-SNAPSHOT")

subprojects {
    group = publishGroup
    version = publishVersion

    apply(plugin = "java-library")
    apply(plugin = "maven-publish")

    repositories { mavenCentral() }

    extensions.configure<JavaPluginExtension> {
        toolchain { languageVersion = JavaLanguageVersion.of(17) }
    }

    tasks.withType<JavaCompile>().configureEach { options.encoding = "UTF-8" }

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
        // Trace logs make test reports grow to hundreds of MB
        systemProperty("org.slf4j.simpleLogger.defaultLogLevel", "info")
    }

    extensions.configure<PublishingExtension> {
        publications { create<MavenPublication>("maven") { from(components["java"]) } }
    }
}
