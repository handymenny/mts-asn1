// Copyright (c) 2026 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.efira

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterNSG
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class EfiraLTERRCTests : AbstractTests() {

    @Test
    fun testUeEutraCapabilityQualcomm() {
        test(
            "UE-EUTRA-Capability",
            "/data/Efira/UeEutraCapabilityQualcomm.txt",
            "/data/oracle/UeEutraCapabilityQualcommEfira.json",
            "/data/oracle/UeEutraCapabilityQualcommEfira.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            asn1Converter = ASN1Converter(ConverterNSG(), listOf(getResourceAsStream("/grammar/LTERRC/EUTRA-RRC-Definitions.asn")!!))
        }
    }
}
