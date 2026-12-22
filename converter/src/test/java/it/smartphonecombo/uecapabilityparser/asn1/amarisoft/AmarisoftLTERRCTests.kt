// Copyright (c) 2023 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.amarisoft

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterAmarisoft
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class AmarisoftLTERRCTests : AbstractTests() {

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability12() {
        test(
            "UE-EUTRA-Capability",
            "/data/amarisoft/UeEutraCapability12.txt",
            "/data/oracle/UeEutraCapability12.json",
            "/data/oracle/UeEutraCapability12.xml"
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
                            "/grammar/LTERRC/EUTRA-RRC-Definitions.asn"
                        )!!
                    )
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
