// Copyright (c) 2022 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.nsg4

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterNSG
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class Nsg4NRRRCTests : AbstractTests() {


    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapability() {
        test(
            "UE-MRDC-Capability",
            "/data/NSG4/UeMrdcCapability.txt",
            "/data/oracle/UeMrdcCapability.json",
            "/data/oracle/UeMrdcCapability.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityKirin() {
        test(
            "UE-MRDC-Capability",
            "/data/NSG4/UeMrdcCapabilityKirin.txt",
            "/data/oracle/UeMrdcCapabilityKirin.json",
            "/data/oracle/UeMrdcCapabilityKirin.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityMediatek() {
        test(
            "UE-MRDC-Capability",
            "/data/NSG4/UeMrdcCapabilityMediatek.txt",
            "/data/oracle/UeMrdcCapabilityMediatek.json",
            "/data/oracle/UeMrdcCapabilityMediatek.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityExynos() {
        test(
            "UE-MRDC-Capability",
            "/data/NSG4/UeMrdcCapabilityExynos.txt",
            "/data/oracle/UeMrdcCapabilityExynos.json",
            "/data/oracle/UeMrdcCapabilityExynos.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapability() {
        test(
            "UE-NR-Capability",
            "/data/NSG4/UeNrCapability.txt",
            "/data/oracle/UeNrCapability.json",
            "/data/oracle/UeNrCapability.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapabilityKirin() {
        test(
            "UE-NR-Capability",
            "/data/NSG4/UeNrCapabilityKirin.txt",
            "/data/oracle/UeNrCapabilityKirin.json",
            "/data/oracle/UeNrCapabilityKirin.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapabilityExynos() {
        test(
            "UE-NR-Capability",
            "/data/NSG4/UeNrCapabilityExynos.txt",
            "/data/oracle/UeNrCapabilityExynos.json",
            "/data/oracle/UeNrCapabilityExynos.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapabilityMediatek() {
        test(
            "UE-NR-Capability",
            "/data/NSG4/UeNrCapabilityMediatek.txt",
            "/data/oracle/UeNrCapabilityMediatek.json",
            "/data/oracle/UeNrCapabilityMediatek.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapabilityOmitEnDc() {
        test(
            "UE-NR-Capability",
            "/data/NSG4/UeNrCapabilityOmitEnDc.txt",
            "/data/oracle/UeNrCapabilityOmitEnDc.json",
            "/data/oracle/UeNrCapabilityOmitEnDc.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            try {
                asn1Converter = ASN1Converter(ConverterNSG(), listOf(
                    getResourceAsStream(
                        "/grammar/NRRRC/NR-RRC-Definitions.asn")!!))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}