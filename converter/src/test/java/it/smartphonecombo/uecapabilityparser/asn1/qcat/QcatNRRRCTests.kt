// Copyright (c) 2023 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.qcat

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterQcat
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class QcatNRRRCTests : AbstractTests() {
    @Test
    @Throws(Exception::class)
    fun testUeNrCapability3CC() {
        test(
            "UE-NR-Capability",
            "/data/qcat/UeNrCapability3CC.txt",
            "/data/oracle/UeNrCapability3CC.json",
            "/data/oracle/UeNrCapability3CC.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityFR2() {
        test(
            "UE-MRDC-Capability",
            "/data/qcat/UeMrdcCapabilityFR2.txt",
            "/data/oracle/UeMrdcCapabilityFR2.json",
            "/data/oracle/UeMrdcCapabilityFR2.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityIpad() {
        test(
            "UE-MRDC-Capability",
            "/data/qcat/UeMrdcCapabilityIpad.txt",
            "/data/oracle/UeMrdcCapabilityIpad.json",
            "/data/oracle/UeMrdcCapabilityIpad.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            try {
                asn1Converter = ASN1Converter(
                    ConverterQcat(), listOf(
                        getResourceAsStream(
                            "/grammar/NRRRC/NR-RRC-Definitions.asn"
                        )!!
                    )
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}