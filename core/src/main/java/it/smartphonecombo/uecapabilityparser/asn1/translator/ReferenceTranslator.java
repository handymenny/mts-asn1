// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.translator;

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Parser;
import it.smartphonecombo.uecapabilityparser.asn1.BitArray;
import it.smartphonecombo.uecapabilityparser.asn1.BitInputStream;
import it.smartphonecombo.uecapabilityparser.asn1.TranslatorContext;
import it.smartphonecombo.uecapabilityparser.asn1.exception.NotHandledCaseException;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatReader;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatWriter;
import it.smartphonecombo.uecapabilityparser.asn1.registry.MainRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ReferenceTranslator extends AbstractTranslator {
    private AbstractTranslator referencedTranslator;

    public AbstractTranslator init(MainRegistry mainRegistry, ASN1Parser.ReferencedTypeContext referencedTypeContext) {
        if (referencedTypeContext.definedType().DOT() != null) {
            throw new NotHandledCaseException();
        }
        String identifier = referencedTypeContext.definedType().IDENTIFIER(0).getText();
        referencedTranslator = mainRegistry.getTranslatorFromName(identifier);
        if (referencedTranslator == null) {
            throw new RuntimeException("Can't find translator " + identifier + " , context : " + referencedTypeContext.getText());
        }
        return this;
    }

    public AbstractTranslator init(MainRegistry mainRegistry, ASN1Parser.ReferencedTypeContext referencedTypeContext, ASN1Parser.ParameterListContext parameterListContext) {
        addParameters(parameterListContext);
        return init(mainRegistry, referencedTypeContext);
    }

    @Override
    public final void encode(String name, BitArray s, FormatReader reader, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        logger.trace("Enter {} encoder, name {}", this.getClass().getSimpleName(), this.name);
        Map<String, String> registry = getRegister(parameters);
        List<String> parametersNeeded = referencedTranslator.getParameters();
        if (parametersNeeded.isEmpty()) {
            referencedTranslator.encode(name, s, reader, translatorContext);
        } else {
            //Building parameter list to pass to target translator
            List<String> inputParameters = new ArrayList<>();
            for (String parameter : parametersNeeded) {
                inputParameters.add(registry.get(parameter));
            }
            referencedTranslator.encode(name, s, reader, translatorContext, inputParameters);
        }
    }

    @Override
    public final void decode(String name, BitInputStream s, FormatWriter writer, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        logger.trace("Enter {} translator, name {}", this.getClass().getSimpleName(), this.name);
        Map<String, String> registry = getRegister(parameters);
        List<String> parametersNeeded = referencedTranslator.getParameters();
        if (parametersNeeded.isEmpty()) {
            referencedTranslator.decode(name, s, writer, translatorContext);
        } else {
            //Building parameter list to pass to target translator
            List<String> inputParameters = new ArrayList<>();
            for (String parameter : parametersNeeded) {
                inputParameters.add(registry.get(parameter));
            }
            referencedTranslator.decode(name, s, writer, translatorContext, inputParameters);
        }
    }
}
