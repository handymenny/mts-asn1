// Copyright (c) 2022 Andrea Mennillo
// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1

import it.smartphonecombo.uecapabilityparser.asn1.converter.AbstractConverter
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatWriter
import it.smartphonecombo.uecapabilityparser.asn1.registry.ConverterRegistry
import it.smartphonecombo.uecapabilityparser.asn1.visitor.ConverterVisitor
import org.antlr.v4.runtime.CharStreams
import org.antlr.v4.runtime.CommonTokenStream
import org.antlr.v4.runtime.atn.PredictionMode
import org.antlr.v4.runtime.tree.ParseTree
import java.io.IOException
import java.io.InputStream

class ASN1Converter {
    private val registry: ConverterRegistry = ConverterRegistry()
    private val converter: AbstractConverter

    constructor(converter: AbstractConverter, tree: ParseTree) {
        this.converter = converter
        beginVisit(tree)
    }

    constructor(converter: AbstractConverter, asnDefinitions: List<InputStream>) {
        this.converter = converter
        for (stream in asnDefinitions) {
            val tree = parseTreeFromStream(stream)
            beginVisit(tree)
        }
    }


    /**
     *
     * This method converts a textual representation of ASN message to the format specified by formatWriter.
     *
     * Note that ASN structures must be properly indented
     *
     * @param messageType the type of the ASN message.
     * @param messageBody the content of the ASN message.
     * @param formatWriter the [FormatWriter] that will store the result of the conversion
     */
    fun convert(messageType: String, messageBody: InputStream, formatWriter: FormatWriter) {
        converter.convert(messageType, messageBody, formatWriter, registry)
    }

    @Throws(IOException::class)
    private fun parseTreeFromStream(stream: InputStream): ParseTree {
        val inputStream = CharStreams.fromStream(stream)
        val asn1Lexer = ASN1Lexer(inputStream)
        val commonTokenStream = CommonTokenStream(asn1Lexer)
        val asn1Parser = ASN1Parser(commonTokenStream)
        asn1Parser.interpreter.predictionMode = PredictionMode.SLL
        return asn1Parser.moduleDefinition()
    }

    private fun beginVisit(tree: ParseTree) {
        ConverterVisitor(registry).visit(tree)
    }
}