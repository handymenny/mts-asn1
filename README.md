# **uecapabilityparser-asn1**
[![tests](https://github.com/handymenny/uecapabilityparser-asn1/actions/workflows/test.yaml/badge.svg?branch=main)](https://github.com/handymenny/uecapabilityparser-asn1/actions/workflows/test.yaml)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](https://github.com/handymenny/uecapabilityparser-asn1/blob/main/LICENSE.txt)

## Description

**uecapabilityparser-asn1** is designed to encode/decode data to/from binary of ASN.1 protocols. Data can be described in various 
dataformat (XML, JSON ...). It use [ANTLR](https://www.antlr.org/) to parse ASN.1 grammar. 

This project is a fork of [mts-asn1](https://github.com/ericsson-mts/mts-asn1) by Ericsson. It is maintained for [uecapabilityparser](https://github.com/handymenny/uecapabilityparser) and only contains the
modules that it needs, plus an XML format used by the tests.

## Modules

| Module | Purpose |
|---|---|
| `antlr` | ASN.1 grammar, lexer and parser |
| `core` | Translators and registries shared by the other modules |
| `kotlin-per` | PER encoding and decoding |
| `converter` | Conversion of text logs (Wireshark, NSG, QCAT, ...) |
| `kotlinx-json` | JSON format |
| `xml` | XML format |

## Installation

Java 17 or newer is required. Artifacts are available on [JitPack](https://jitpack.io), use a commit hash as version:

```kotlin
repositories { maven("https://jitpack.io") }

dependencies { implementation("com.github.handymenny.uecapabilityparser-asn1:kotlin-per:<commit>") }
```

To build and test the project locally, run `./gradlew build`.

## Usage

See [here](https://github.com/ericsson-mts/mts-asn1/wiki/User-guide)

## DISCLAIMER

While we do our best to support protocols described in ASN.1 and (U)PER encoding, we cannot guarantee that our project 
is error free. uecapabilityparser-asn1 evolve depending of the needs, please consider to [report](https://github.com/ericsson-mts/mts-asn1/wiki/Report) or contributing if you want a new feature or revise an existing one.
