# **mts-asn1**
[![tests](https://github.com/handymenny/mts-asn1/actions/workflows/test.yaml/badge.svg?branch=master)](https://github.com/handymenny/mts-asn1/actions/workflows/test.yaml)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](https://github.com/handymenny/mts-asn1/blob/master/LICENSE.txt)

## Description

**mts-asn1** project is designed to encode/decode data to/from binary of ASN.1 protocols. Data can be described in various 
dataformat (XML, JSON ...). It use [ANTLR](https://www.antlr.org/) to parse ASN.1 grammar. 

This fork is maintained for [uecapabilityparser](https://github.com/handymenny/uecapabilityparser) and only contains the
modules that it needs, plus an XML format used by the tests.

## Modules

| Module | Purpose |
|---|---|
| `mts-asn1-antlr` | ASN.1 grammar, lexer and parser |
| `mts-asn1-core` | Translators and registries shared by the other modules |
| `mts-asn1-kotlin-per` | PER encoding and decoding |
| `mts-asn1-converter` | Conversion of text logs (Wireshark, NSG, QCAT, ...) |
| `mts-asn1-kotlinx-json` | JSON format |
| `mts-asn1-xml` | XML format |

## Installation

Java 17 or newer is required. Artifacts are available on [JitPack](https://jitpack.io), use a commit hash as version:

```kotlin
repositories { maven("https://jitpack.io") }

dependencies { implementation("com.github.handymenny.mts-asn1:mts-asn1-kotlin-per:<commit>") }
```

To build and test the project locally, run `./gradlew build`.

## Usage

See [here](https://github.com/ericsson-mts/mts-asn1/wiki/User-guide)

## DISCLAIMER

While we do our best to support protocols described in ASN.1 and (U)PER encoding, we cannot guarantee that our project 
is error free. mts-asn1 evolve depending of the needs, please consider to [report](https://github.com/ericsson-mts/mts-asn1/wiki/Report) or contributing if you want a new feature or revise an existing one.
