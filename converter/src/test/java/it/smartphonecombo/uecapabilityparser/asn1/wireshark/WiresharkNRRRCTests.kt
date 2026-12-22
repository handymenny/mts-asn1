/*
 * Copyright 2022 Andrea Mennillo, git at amennillo dot eu
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package it.smartphonecombo.uecapabilityparser.asn1.wireshark

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Converter
import it.smartphonecombo.uecapabilityparser.asn1.AbstractTests
import it.smartphonecombo.uecapabilityparser.asn1.converter.ConverterWireshark
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test

class WiresharkNRRRCTests : AbstractTests() {


    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapability() {
        test(
            "UE-MRDC-Capability",
            "/data/Wireshark/UeMrdcCapability.txt",
            "/data/oracle/UeMrdcCapability.json",
            "/data/oracle/UeMrdcCapability.xml"
        )

    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityKirin() {
        test(
            "UE-MRDC-Capability",
            "/data/Wireshark/UeMrdcCapabilityKirin.txt",
            "/data/oracle/UeMrdcCapabilityKirin.json",
            "/data/oracle/UeMrdcCapabilityKirin.xml"
        )

    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityMediatek() {
        test(
            "UE-MRDC-Capability",
            "/data/Wireshark/UeMrdcCapabilityMediatek.txt",
            "/data/oracle/UeMrdcCapabilityMediatek.json",
            "/data/oracle/UeMrdcCapabilityMediatek.xml"
        )

    }

    @Test
    @Throws(Exception::class)
    fun testUeMrdcCapabilityExynos() {
        test(
            "UE-MRDC-Capability",
            "/data/Wireshark/UeMrdcCapabilityExynos.txt",
            "/data/oracle/UeMrdcCapabilityExynos.json",
            "/data/oracle/UeMrdcCapabilityExynos.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapability() {
        test(
            "UE-NR-Capability",
            "/data/Wireshark/UeNrCapability.txt",
            "/data/oracle/UeNrCapability.json",
            "/data/oracle/UeNrCapability.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapabilityKirin() {
        test(
            "UE-NR-Capability",
            "/data/Wireshark/UeNrCapabilityKirin.txt",
            "/data/oracle/UeNrCapabilityKirin.json",
            "/data/oracle/UeNrCapabilityKirin.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapabilityMediatek() {
        test(
            "UE-NR-Capability",
            "/data/Wireshark/UeNrCapabilityMediatek.txt",
            "/data/oracle/UeNrCapabilityMediatek.json",
            "/data/oracle/UeNrCapabilityMediatek.xml"
        )
    }

    @Test
    @Throws(Exception::class)
    fun testUeNrCapabilityExynos() {
        test(
            "UE-NR-Capability",
            "/data/Wireshark/UeNrCapabilityExynos.txt",
            "/data/oracle/UeNrCapabilityExynos.json",
            "/data/oracle/UeNrCapabilityExynos.xml"
        )
    }

    companion object {
        @BeforeAll
        @JvmStatic
        fun init() {
            try {
                asn1Converter = ASN1Converter(ConverterWireshark(), listOf(
                    getResourceAsStream(
                        "/grammar/NRRRC/NR-RRC-Definitions.asn")!!))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}