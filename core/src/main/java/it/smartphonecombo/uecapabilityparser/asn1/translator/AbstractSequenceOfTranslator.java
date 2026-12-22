// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT
package it.smartphonecombo.uecapabilityparser.asn1.translator;

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Parser;
import it.smartphonecombo.uecapabilityparser.asn1.BitArray;
import it.smartphonecombo.uecapabilityparser.asn1.BitInputStream;
import it.smartphonecombo.uecapabilityparser.asn1.TranslatorContext;
import it.smartphonecombo.uecapabilityparser.asn1.constraint.Constraints;
import it.smartphonecombo.uecapabilityparser.asn1.exception.NotHandledCaseException;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatReader;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatWriter;
import it.smartphonecombo.uecapabilityparser.asn1.registry.MainRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public abstract class AbstractSequenceOfTranslator extends AbstractTranslator {

    protected AbstractTranslator typeTranslator;
    protected Constraints constraints;
    protected List<String> actualParameters = new ArrayList<>();

    public AbstractTranslator init(MainRegistry mainRegistry, ASN1Parser.SequenceOfTypeContext sequenceOfTypeContext) throws NotHandledCaseException {
        constraints = new Constraints(mainRegistry);
        if (sequenceOfTypeContext.sizeConstraint() != null) {
            constraints.addSizeConstraint(sequenceOfTypeContext.sizeConstraint());
            if (!constraints.hasSizeConstraint()) {
                throw new RuntimeException();
            }
        } else if (sequenceOfTypeContext.constraint() != null) {
            throw new NotHandledCaseException();
        }
        typeTranslator = mainRegistry.getTranslator(sequenceOfTypeContext.asnType());
        if ((sequenceOfTypeContext.asnType().referencedType() != null) && (sequenceOfTypeContext.asnType().referencedType().definedType().actualParameterList() != null)) {
            handleParameters(sequenceOfTypeContext.asnType().referencedType().definedType().actualParameterList());
        }
        return this;
    }

    public AbstractTranslator init(MainRegistry mainRegistry, ASN1Parser.SequenceOfTypeContext sequenceOfTypeContext, ASN1Parser.ParameterListContext parameterListContext) {
        addParameters(parameterListContext);
        return init(mainRegistry, sequenceOfTypeContext);
    }

    private void handleParameters(ASN1Parser.ActualParameterListContext actualParameterListContext) {
        for (ASN1Parser.ActualParameterContext actualParameterContext : actualParameterListContext.actualParameter()) {
            if (actualParameterContext.value() != null) {
                if (actualParameterContext.value().builtinValue().objectIdentifierValue() != null) {
                    if (actualParameterContext.value().builtinValue().objectIdentifierValue().objIdComponentsList() != null) {
                        if (actualParameterContext.value().builtinValue().objectIdentifierValue().objIdComponentsList().objIdComponents().size() == 1) {
                            if (actualParameterContext.value().builtinValue().objectIdentifierValue().objIdComponentsList().objIdComponents(0).IDENTIFIER() != null
                                    && actualParameterContext.value().builtinValue().objectIdentifierValue().objIdComponentsList().objIdComponents(0).L_PARAN() == null) {
                                actualParameters.add(actualParameterContext.value().builtinValue().objectIdentifierValue().objIdComponentsList().objIdComponents(0).IDENTIFIER().getText());
                            }
                        } else {
                            throw new NotHandledCaseException();
                        }
                    } else {
                        throw new NotHandledCaseException();
                    }
                } else {
                    throw new NotHandledCaseException();
                }
            } else {
                throw new NotHandledCaseException("asnType");
            }
        }
    }

    @Override
    public final void encode(String inputName, BitArray s, FormatReader reader, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        int numberOfComponents = reader.enterArray(inputName);
        doEncode(s, reader, numberOfComponents, getRegister(parameters));
        reader.leaveArray(inputName);
    }

    public abstract void doEncode(BitArray s, FormatReader reader, int numberOfComponents, Map<String, String> registry) throws Exception;

    @Override
    public final void decode(String name, BitInputStream s, FormatWriter writer, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        writer.enterArray(name);
        try {
            doDecode(s, writer, getRegister(parameters));
        } finally {
            writer.leaveArray(name);
        }
    }

    protected abstract void doDecode(BitInputStream s, FormatWriter writer, Map<String, String> registry) throws Exception;

    @Override
    public String toString() {
        return "AbstractSequenceOfTranslator{"
                + "typeTranslator=" + typeTranslator
                + ", constraints=" + constraints
                + ", actualParameters=" + actualParameters
                + ", name='" + name + '\''
                + ", parameters=" + parameters
                + '}';
    }
}
