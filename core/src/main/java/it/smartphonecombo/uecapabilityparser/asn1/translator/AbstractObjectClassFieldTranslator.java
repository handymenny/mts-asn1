// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.translator;

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Parser;
import it.smartphonecombo.uecapabilityparser.asn1.BitArray;
import it.smartphonecombo.uecapabilityparser.asn1.BitInputStream;
import it.smartphonecombo.uecapabilityparser.asn1.TranslatorContext;
import it.smartphonecombo.uecapabilityparser.asn1.classhandler.ClassHandler;
import it.smartphonecombo.uecapabilityparser.asn1.constraint.Constraints;
import it.smartphonecombo.uecapabilityparser.asn1.exception.InvalidParameterException;
import it.smartphonecombo.uecapabilityparser.asn1.exception.NotHandledCaseException;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatReader;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatWriter;
import it.smartphonecombo.uecapabilityparser.asn1.registry.MainRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public abstract class AbstractObjectClassFieldTranslator extends AbstractTranslator {
    protected ClassHandler classHandler;
    protected String fieldName;
    protected Constraints constraints;

    public AbstractTranslator init(MainRegistry mainRegistry, ASN1Parser.ObjectClassFieldTypeContext objectClassFieldTypeContext, List<ASN1Parser.ConstraintContext> constraintContext) {
        if (objectClassFieldTypeContext.definedObjectClass().IDENTIFIER(0) != null) {
            if (objectClassFieldTypeContext.definedObjectClass().DOT() == null) {
                classHandler = mainRegistry.getClassHandler(objectClassFieldTypeContext.definedObjectClass().IDENTIFIER(0).getText());
            } else {
                throw new NotHandledCaseException();
            }
        } else {
            throw new NotHandledCaseException();
        }

        if (objectClassFieldTypeContext.fieldName().DOT(0) == null) {
            fieldName = objectClassFieldTypeContext.fieldName().IDENTIFIER(0).getText();
        } else {
            throw new NotHandledCaseException();
        }

        if (constraintContext.size() != 1) {
            throw new NotHandledCaseException(" sizeConstraint " + constraintContext.toString());
        }
        constraints = new Constraints(mainRegistry);
        constraints.addConstraint(constraintContext.get(0));
        parameters.add(new Parameter("classObjectSet", constraints.getObjectSetName()));
        return this;
    }


    @Override
    public final void encode(String name, BitArray s, FormatReader reader, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        doEncode(name, s, reader, translatorContext, getRegister(parameters));
    }

    @Override
    public final void decode(String name, BitInputStream s, FormatWriter writer, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        doDecode(name, s, writer, translatorContext, getRegister(parameters));
    }

    public abstract void doEncode(String name, BitArray s, FormatReader reader, TranslatorContext translatorContext, Map<String, String> registry) throws Exception;


    protected abstract void doDecode(String name, BitInputStream s, FormatWriter writer, TranslatorContext translatorContext, Map<String, String> registry) throws Exception;


    @Override
    public String toString() {
        return "AbstractObjectClassFieldTranslator{" +
                "fieldName='" + fieldName + '\'' +
                '}';
    }

    @Override
    public List<String> getParameters() {
        List<String> parameterList = new ArrayList<>();
        if (constraints.getObjectSetName() == null) {
            throw new InvalidParameterException("Need an object set name");
        }
        parameterList.add(constraints.getObjectSetName());
        return parameterList;
    }
}
