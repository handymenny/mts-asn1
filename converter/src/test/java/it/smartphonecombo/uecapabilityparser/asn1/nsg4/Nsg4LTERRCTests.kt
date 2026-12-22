// Copyright (c) 2022 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.nsg4

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterNSG
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class Nsg4LTERRCTests : AbstractTests() {
    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG4/UeEutraCapability.txt",
            "/data/oracle/UeEutraCapability.json",
            "/data/oracle/UeEutraCapability.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapabilityBandCombinationAdd2() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG4/UeEutraCapabilityBandCombinationAdd2.txt",
            "/data/oracle/UeEutraCapabilityBandCombinationAdd2.json",
            "/data/oracle/UeEutraCapabilityBandCombinationAdd2.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUEEutraCapabilityRequestDiffFallback() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG4/UeEutraCapabilityRequestDiffFallback.txt",
            "/data/oracle/UeEutraCapabilityRequestDiffFallback.json",
            "/data/oracle/UeEutraCapabilityRequestDiffFallback.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUEEutraCapabilitySkipFallback() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG4/UeEutraCapabilitySkipFallback.txt",
            "/data/oracle/UeEutraCapabilitySkipFallback.json",
            "/data/oracle/UeEutraCapabilitySkipFallback.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapabilityKirin() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG4/UeEutraCapabilityKirin.txt",
            "/data/oracle/UeEutraCapabilityKirin.json",
            "/data/oracle/UeEutraCapabilityKirin.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapabilityMediatek() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG4/UeEutraCapabilityMediatek.txt",
            "/data/oracle/UeEutraCapabilityMediatek.json",
            "/data/oracle/UeEutraCapabilityMediatek.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapabilityExynos() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG4/UeEutraCapabilityExynos.txt",
            "/data/oracle/UeEutraCapabilityExynos.json",
            "/data/oracle/UeEutraCapabilityExynos.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUEEutraCapabilityBandCombination1024qam() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG4/UeEutraCapabilityBandCombination1024qam.txt",
            "/data/oracle/UeEutraCapabilityBandCombination1024qam.json",
            "/data/oracle/UeEutraCapabilityBandCombination1024qam.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUEEutraCapabilityBandCombinationReduced1024qam() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG4/UeEutraCapabilityBandCombinationReduced1024qam.txt",
            "/data/oracle/UeEutraCapabilityBandCombinationReduced1024qam.json",
            "/data/oracle/UeEutraCapabilityBandCombinationReduced1024qam.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapabilityOmitEnDc() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG4/UeEutraCapabilityOmitEnDc.txt",
            "/data/oracle/UeEutraCapabilityOmitEnDc.json",
            "/data/oracle/UeEutraCapabilityOmitEnDc.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            try {
                asn1Converter = ASN1Converter(ConverterNSG(), listOf(
                    getResourceAsStream(
                        "/grammar/LTERRC/EUTRA-RRC-Definitions.asn")!!))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}