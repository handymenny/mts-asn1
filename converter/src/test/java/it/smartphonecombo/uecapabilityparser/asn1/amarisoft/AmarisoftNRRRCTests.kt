// Copyright (c) 2023 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.amarisoft

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterAmarisoft
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class AmarisoftNRRRCTests : AbstractTests() {
    @Test
    @Throws(Exception::class)
    fun testUeNrCapability5() {
        test(
            "UE-NR-Capability",
            "/data/amarisoft/UeNrCapability5.txt",
            "/data/oracle/UeNrCapability5.json",
            "/data/oracle/UeNrCapability5.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapability6() {
        test(
            "UE-NR-Capability",
            "/data/amarisoft/UeNrCapability6.txt",
            "/data/oracle/UeNrCapability6.json",
            "/data/oracle/UeNrCapability6.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            try {
                asn1Converter = ASN1Converter(
                    ConverterAmarisoft(), listOf(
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
