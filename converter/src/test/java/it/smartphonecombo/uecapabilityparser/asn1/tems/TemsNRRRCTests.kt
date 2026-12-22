// Copyright (c) 2023 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.tems

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterTems
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterWireshark
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class TemsNRRRCTests : AbstractTests() {
    @Test
    @Throws(Exception::class)
    fun testUeNrCapability3() {
        test(
            "UE-NR-Capability",
            "/data/tems/UeNrCapability3.txt",
            "/data/oracle/UeNrCapability3.json",
            "/data/oracle/UeNrCapability3.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapability4() {
        test(
            "UE-NR-Capability",
            "/data/tems/UeNrCapability4.txt",
            "/data/oracle/UeNrCapability4.json",
            "/data/oracle/UeNrCapability4.xml"
        )
    }


    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapability3() {
        test(
            "UE-MRDC-Capability",
            "/data/tems/UeMrdcCapability3.txt",
            "/data/oracle/UeMrdcCapability3.json",
            "/data/oracle/UeMrdcCapability3.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapability4() {
        test(
            "UE-MRDC-Capability",
            "/data/tems/UeMrdcCapability4.txt",
            "/data/oracle/UeMrdcCapability4.json",
            "/data/oracle/UeMrdcCapability4.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            try {
                asn1Converter = ASN1Converter(ConverterTems(), listOf(
                    getResourceAsStream(
                        "/grammar/NRRRC/NR-RRC-Definitions.asn")!!))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
