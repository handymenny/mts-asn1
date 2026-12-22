// Copyright (c) 2022 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.wireshark

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterWireshark
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class WiresharkNRRRCTests : AbstractTests() {


    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapability() {
        test(
            "UE-MRDC-Capability",
            "/data/Wireshark/UeMrdcCapability.txt",
            "/data/oracle/UeMrdcCapability.json",
            "/data/oracle/UeMrdcCapability.xml"
        )

    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityKirin() {
        test(
            "UE-MRDC-Capability",
            "/data/Wireshark/UeMrdcCapabilityKirin.txt",
            "/data/oracle/UeMrdcCapabilityKirin.json",
            "/data/oracle/UeMrdcCapabilityKirin.xml"
        )

    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityMediatek() {
        test(
            "UE-MRDC-Capability",
            "/data/Wireshark/UeMrdcCapabilityMediatek.txt",
            "/data/oracle/UeMrdcCapabilityMediatek.json",
            "/data/oracle/UeMrdcCapabilityMediatek.xml"
        )

    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityExynos() {
        test(
            "UE-MRDC-Capability",
            "/data/Wireshark/UeMrdcCapabilityExynos.txt",
            "/data/oracle/UeMrdcCapabilityExynos.json",
            "/data/oracle/UeMrdcCapabilityExynos.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapability() {
        test(
            "UE-NR-Capability",
            "/data/Wireshark/UeNrCapability.txt",
            "/data/oracle/UeNrCapability.json",
            "/data/oracle/UeNrCapability.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapabilityKirin() {
        test(
            "UE-NR-Capability",
            "/data/Wireshark/UeNrCapabilityKirin.txt",
            "/data/oracle/UeNrCapabilityKirin.json",
            "/data/oracle/UeNrCapabilityKirin.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapabilityMediatek() {
        test(
            "UE-NR-Capability",
            "/data/Wireshark/UeNrCapabilityMediatek.txt",
            "/data/oracle/UeNrCapabilityMediatek.json",
            "/data/oracle/UeNrCapabilityMediatek.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapabilityExynos() {
        test(
            "UE-NR-Capability",
            "/data/Wireshark/UeNrCapabilityExynos.txt",
            "/data/oracle/UeNrCapabilityExynos.json",
            "/data/oracle/UeNrCapabilityExynos.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            try {
                asn1Converter = ASN1Converter(ConverterWireshark(), listOf(
                    getResourceAsStream(
                        "/grammar/NRRRC/NR-RRC-Definitions.asn")!!))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}