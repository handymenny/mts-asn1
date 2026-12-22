// Copyright (c) 2022 Andrea Mennillo
// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.registry

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Parser.*
import org.antlr.v4.runtime.ParserRuleContext
import java.math.BigInteger
import java.util.concurrent.ConcurrentHashMap

/**
 * Used to store types from .asn files which are parsed with
 * [ConverterVisitor][it.smartphonecombo.uecapabilityparser.asn1.visitor.ConverterVisitor]
 */
class ConverterRegistry {
    private val typeIndexingRegistry: MutableMap<String, TypeAssignmentContext> = ConcurrentHashMap()

    fun addAssignment(assignmentContext: AssignmentContext) {
        if (null != assignmentContext.typeAssignment()) {
            typeIndexingRegistry[assignmentContext.IDENTIFIER().text] = assignmentContext.typeAssignment()
        }
    }

    /**
     *
     * This method returns the type referenced by CONTAINING/ENCODED, if any
     *
     * @param ctx the context of an ASN.1 type
     * @return The [ParserRuleContext]  referenced by CONTAINING/ENCODED or null
     */
    fun getContaining(ctx: AsnTypeContext): ParserRuleContext? {
        if (ctx.constraint().size > 0 && ctx.constraint()[0] != null) {
            val contentsConstraint = ctx.constraint(0).constraintSpec().generalConstraint().contentsConstraint()
            if (contentsConstraint.ENCODED_LITERAL() != null || contentsConstraint.CONTAINING_LITERAL() != null) {
                return getType(contentsConstraint.asnType())
            }
        }
        return null
    }

    /**
     *
     * This method returns the type referenced by CONTAINING/ENCODED, if any
     *
     * @param identifier the identifier of an ASN.1 type
     * @return The [ParserRuleContext] referenced by CONTAINING/ENCODED or null
     */
    fun getContaining(identifier: String): ParserRuleContext? {
        return getTranslatorContext(identifier)?.let { type ->
            getContaining(type.asnType())
        }
    }

    /**
     *
     * This method returns the lower bound limit of the size constraint or null if missing
     *
     * @param ctx the context of an ASN.1 type
     * @return Lower bound size as [BigInteger]
     */
    fun getLowerBoundSizeConstraint(ctx: AsnTypeContext): BigInteger? {
        var subType: SubtypeElementsContext? = null
        var constraint = ctx.constraint(0)

        while (constraint != null) {
            subType = constraint.constraintSpec()?.subtypeConstraint()?.elementSetSpecs()?.rootElementSetSpec()
                ?.elementSetSpec()?.unions()?.intersections(0)?.intersectionElements(0)
                ?.elements()?.subtypeElements()
            val sizeConstraint = subType?.sizeConstraint()
            constraint = sizeConstraint?.constraint()
        }

        return subType?.value(0)?.builtinValue()?.let { size ->
            BigInteger(size.text)
        }
    }

    /**
     *
     * This method returns the lower bound limit of the size constraint or null if missing
     *
     * @param identifier the identifier of an ASN.1 type
     * @return Lower bound limit as [BigInteger]
     */
    fun getLowerBoundSizeConstraint(identifier: String): BigInteger? {
        return getTranslatorContext(identifier)?.let { type ->
            getLowerBoundSizeConstraint(type.asnType())
        }
    }

    /**
     *
     * This method returns the builtin type context of the given ASN.1 type or null if missing
     *
     * @param identifier the identifier of an ASN.1 type
     * @return builtin type context as [BuiltinTypeContext]
     */
    fun getType(identifier: String): ParserRuleContext? {
        return getTranslatorContext(identifier)?.asnType()?.let { getType(it) }
    }

    /**
     *
     * This method returns the builtin type context of the given ASN.1 type or null if missing
     *
     * @param ctx the context of an ASN.1 type
     * @return builtin type context as [BuiltinTypeContext]
     */
    fun getType(ctx: AsnTypeContext): ParserRuleContext? {
        var builtin = ctx.builtinType()
        if (builtin == null) {
            val referencedType = referencedType(ctx)
            if (referencedType != null) {
                builtin = getTranslatorContext(referencedType)?.asnType()?.builtinType()
            }
        }

        return builtin.enumeratedType()
            ?: builtin.sequenceType()
            ?: builtin.sequenceOfType()
            ?: builtin.integerType()
            ?: builtin.bitStringType()
            ?: builtin.choiceType()
            ?: builtin.octetStringType()
            ?: builtin.characterStringType()
            ?: builtin.objectClassFieldType()
            ?: builtin.objectidentifiertype()
            ?: builtin.realType()
            ?: builtin.setOfType()
            ?: builtin.setType()
            ?: builtin
    }

    private fun getTranslatorContext(identifier: String): TypeAssignmentContext? {
        return typeIndexingRegistry[identifier]
    }

    private fun referencedType(ctx: AsnTypeContext): String? {
        return ctx.referencedType()?.definedType()?.IDENTIFIER(0)?.text
    }
}