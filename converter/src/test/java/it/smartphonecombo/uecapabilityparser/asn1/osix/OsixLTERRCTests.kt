// Copyright (c) 2022 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.osix

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterOsix
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class OsixLTERRCTests : AbstractTests() {
    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability6() {
        test(
            "UE-EUTRA-Capability",
            "/data/osix/UeEutraCapability6.txt",
            "/data/oracle/UeEutraCapability6.json",
            "/data/oracle/UeEutraCapability6.xml"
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