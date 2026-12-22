// Copyright (c) 2022 Andrea Mennillo
// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1

import com.fasterxml.jackson.databind.ObjectMapper
import net.javacrumbs.jsonunit.JsonAssert
import org.custommonkey.xmlunit.XMLUnit
import org.junit.jupiter.api.Assertions
import java.io.InputStream
import java.io.StringWriter
import javax.xml.transform.OutputKeys
import javax.xml.transform.TransformerFactory
import javax.xml.transform.dom.DOMSource
import javax.xml.transform.stream.StreamResult

open class AbstractTests {

    @Throws(Exception::class)
    fun test(type: String, textPath: String, expectedJsonPath: String, expectedXmlPath: String) {
        testConversion(type, textPath, expectedJsonPath, expectedXmlPath)
    }

    @Throws(Exception::class)
    fun testConversion(type: String, textPath: String, expectedJsonPath: String, expectedXmlPath: String) {
        //JSON conversion test
        run {
            val formatWriter = KotlinJsonFormatWriter()
            asn1Converter?.convert(type, getResourceAsStream(textPath)!!, formatWriter)
            val actual = formatWriter.jsonNode.toString()
            val expected = getResourceAsText(expectedJsonPath)!!
            JsonAssert.assertJsonEquals(expected, actual)
        }

        //XML conversion test
        run {
            val formatWriter = XMLFormatWriter()
            asn1Converter?.convert(type, getResourceAsStream(textPath)!!, formatWriter)
            val tf = TransformerFactory.newInstance()
            val transformer = tf.newTransformer()
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes")
            transformer.setOutputProperty(OutputKeys.INDENT, "yes")
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8")
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4")
            val writer = StringWriter()
            transformer.transform(DOMSource(formatWriter.result), StreamResult(writer))
            val actual = writer.toString()
            val expected = getResourceAsText(expectedXmlPath)!!
            XMLUnit.setIgnoreWhitespace(true)
            val diff = XMLUnit.compareXML(expected, actual)
            Assertions.assertTrue(diff.similar(), "$diff\nActual document is :\n$actual")
        }
    }

    private fun getResourceAsText(path: String): String? =
        object {}.javaClass.getResource(path)?.readText()

    companion object {
        var asn1Converter: ASN1Converter? = null

        @JvmStatic
        internal fun getResourceAsStream(path: String): InputStream? =
            object {}.javaClass.getResourceAsStream(path)
    }
}