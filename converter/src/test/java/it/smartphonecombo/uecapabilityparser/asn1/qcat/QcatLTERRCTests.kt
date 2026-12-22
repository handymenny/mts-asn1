// Copyright (c) 2023 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.qcat

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterQcat
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class QcatLTERRCTests : AbstractTests() {
    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability7() {
        test(
            "UE-EUTRA-Capability",
            "/data/qcat/UeEutraCapability7.txt",
            "/data/oracle/UeEutraCapability7.json",
            "/data/oracle/UeEutraCapability7.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability8() {
        test(
            "UE-EUTRA-Capability",
            "/data/qcat/UeEutraCapability8.txt",
            "/data/oracle/UeEutraCapability8.json",
            "/data/oracle/UeEutraCapability8.xml"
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