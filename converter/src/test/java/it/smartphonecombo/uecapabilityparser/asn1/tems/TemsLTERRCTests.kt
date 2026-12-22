// Copyright (c) 2023 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.tems

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterTems
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterWireshark
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class TemsLTERRCTests : AbstractTests() {
    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability9() {
        test(
            "UE-EUTRA-Capability",
            "/data/tems/UeEutraCapability9.txt",
            "/data/oracle/UeEutraCapability9.json",
            "/data/oracle/UeEutraCapability9.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability10() {
        test(
            "UE-EUTRA-Capability",
            "/data/tems/UeEutraCapability10.txt",
            "/data/oracle/UeEutraCapability10.json",
            "/data/oracle/UeEutraCapability10.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability11() {
        test(
            "UE-EUTRA-Capability",
            "/data/tems/UeEutraCapability11.txt",
            "/data/oracle/UeEutraCapability11.json",
            "/data/oracle/UeEutraCapability11.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            try {
                asn1Converter = ASN1Converter(ConverterTems(), listOf(
                    getResourceAsStream(
                        "/grammar/LTERRC/EUTRA-RRC-Definitions.asn")!!))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
