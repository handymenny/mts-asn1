// Copyright (c) 2022 Andrea Mennillo
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.nsg2

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterNSG
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test


class Nsg2LTERRCTests : AbstractTests() {
    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability2() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG2/UeEutraCapability2.txt",
            "/data/oracle/UeEutraCapability2.json",
            "/data/oracle/UeEutraCapability2.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability3() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG2/UeEutraCapability3.txt",
            "/data/oracle/UeEutraCapability3.json",
            "/data/oracle/UeEutraCapability3.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability4() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG2/UeEutraCapability4.txt",
            "/data/oracle/UeEutraCapability4.json",
            "/data/oracle/UeEutraCapability4.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeEutraCapability5() {
        test(
            "UE-EUTRA-Capability",
            "/data/NSG2/UeEutraCapability5.txt",
            "/data/oracle/UeEutraCapability5.json",
            "/data/oracle/UeEutraCapability5.xml"
        )
    }



    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            try {
                asn1Converter = ASN1Converter(ConverterNSG(), listOf(
                    getResourceAsStream(
                        "/grammar/LTERRC/EUTRA-RRC-Definitions.asn")!!))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}