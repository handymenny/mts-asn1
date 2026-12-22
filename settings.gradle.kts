rootProject.name = "mts-asn1"

include(
    "mts-asn1-antlr",
    "mts-asn1-core",
    "mts-asn1-json",
    "mts-asn1-kotlinx-json",
    "mts-asn1-xml",
    "mts-asn1-per",
    "mts-asn1-kotlin-per",
    "mts-asn1-converter",
)

// Check if we're in CI
val isCiServer = System.getenv().containsKey("CI")

// Cache build artifacts only in CI
buildCache { local { isEnabled = isCiServer } }
