/*
 * Copyright 2023 Andrea Mennillo, git at amennillo dot eu
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package it.smartphonecombo.uecapabilityparser.asn1.qcat

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterQcat
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class QcatNRRRCTests : AbstractTests() {
    @Test
    @Throws(Exception::class)
    fun testUeNrCapability3CC() {
        test(
            "UE-NR-Capability",
            "/data/qcat/UeNrCapability3CC.txt",
            "/data/oracle/UeNrCapability3CC.json",
            "/data/oracle/UeNrCapability3CC.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityFR2() {
        test(
            "UE-MRDC-Capability",
            "/data/qcat/UeMrdcCapabilityFR2.txt",
            "/data/oracle/UeMrdcCapabilityFR2.json",
            "/data/oracle/UeMrdcCapabilityFR2.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityIpad() {
        test(
            "UE-MRDC-Capability",
            "/data/qcat/UeMrdcCapabilityIpad.txt",
            "/data/oracle/UeMrdcCapabilityIpad.json",
            "/data/oracle/UeMrdcCapabilityIpad.xml"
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