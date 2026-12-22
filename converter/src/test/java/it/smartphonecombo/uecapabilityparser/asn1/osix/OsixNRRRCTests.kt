// Copyright (c) 2022 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.osix

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterOsix
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class OsixNRRRCTests : AbstractTests() {
    @Test
    @Throws(Exception::class)
    fun testUeNrCapability2() {
        test(
            "UE-NR-Capability",
            "/data/osix/UeNrCapability2.txt",
            "/data/oracle/UeNrCapability2.json",
            "/data/oracle/UeNrCapability2.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapability2() {
        test(
            "UE-MRDC-Capability",
            "/data/osix/UeMrdcCapability2.txt",
            "/data/oracle/UeMrdcCapability2.json",
            "/data/oracle/UeMrdcCapability2.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            try {
                asn1Converter = ASN1Converter(
                    ConverterOsix(), listOf(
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