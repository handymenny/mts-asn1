rootProject.name = "uecapabilityparser-asn1"

include(
    "antlr",
    "core",
    "json",
    "xml",
    "per",
    "converter",
)

// Check if we're in CI
val isCiServer = System.getenv().containsKey("CI")

// Cache build artifacts only in CI
buildCache { local { isEnabled = isCiServer } }
