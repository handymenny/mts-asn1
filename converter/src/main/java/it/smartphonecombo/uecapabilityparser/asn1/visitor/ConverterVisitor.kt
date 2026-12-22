// Copyright (c) 2022 Andrea Mennillo
// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.visitor

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Parser.AssignmentContext
import it.smartphonecombo.uecapabilityparser.asn1.ASN1ParserBaseVisitor
import it.smartphonecombo.uecapabilityparser.asn1.registry.ConverterRegistry

/**
 * Visitor down-sized for the converter module, it visits only types and stores them in [ConverterRegistry]
 */
class ConverterVisitor(private var converterRegistry: ConverterRegistry) : ASN1ParserBaseVisitor<Any?>() {
    override fun visitAssignment(ctx: AssignmentContext): Any? {
        converterRegistry.addAssignment(ctx)
        return null
    }
}