// Copyright (c) 2026 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.efira

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterNSG
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class EfiraNRRRCTests : AbstractTests() {

    @Test
    fun testUeNrCapabilityMediatek() {
        test(
            "UE-NR-Capability",
            "/data/Efira/UeNrCapabilityMediatek.txt",
            "/data/oracle/UeNrCapabilityMediatekEfira.json",
            "/data/oracle/UeNrCapabilityMediatekEfira.xml"
        )
    }

    @Test
    fun testUeMrdcCapabilityMediatek() {
        test(
            "UE-MRDC-Capability",
            "/data/Efira/UeMrdcCapabilityMediatek.txt",
            "/data/oracle/UeMrdcCapabilityMediatekEfira.json",
            "/data/oracle/UeMrdcCapabilityMediatekEfira.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            asn1Converter = ASN1Converter(ConverterNSG(), listOf(getResourceAsStream("/grammar/NRRRC/NR-RRC-Definitions.asn")!!))
        }
    }
}
