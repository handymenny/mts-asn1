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

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractEnumeratedTranslator extends AbstractTranslator {

    protected ArrayList<String> fieldList = new ArrayList<>();
    protected boolean exceptionSpec = false;
    protected boolean hasExtensionMarker = false;
    protected ArrayList<String> additionalFieldsList = new ArrayList<>();

    public AbstractTranslator init(ASN1Parser.EnumeratedTypeContext enumeratedTypeContext) {
        if (enumeratedTypeContext.enumerations().ELLIPSIS() != null) {
            hasExtensionMarker = true;
        }
        enumeratedTypeContext.enumerations().rootEnumeration().enumeration().enumerationItem().forEach(enumerationItemContext -> {
            if (enumerationItemContext.IDENTIFIER() != null) {
                fieldList.add(enumerationItemContext.IDENTIFIER().getText());
            } else if (enumerationItemContext.namedNumber() != null) {
                if (enumerationItemContext.namedNumber().definedValue() != null) {
                    throw new NotHandledCaseException();
                } else {
                    fieldList.add(enumerationItemContext.namedNumber().IDENTIFIER().getText());
                }
            } else {
                fieldList.add(enumerationItemContext.value().getText());
            }
        });

        if (enumeratedTypeContext.enumerations().exceptionSpec() != null) {
            exceptionSpec = true;
        }
        if (enumeratedTypeContext.enumerations().additionalEnumeration() != null) {
            enumeratedTypeContext.enumerations().additionalEnumeration().enumeration().enumerationItem().forEach(enumerationItemContext -> {
                if (enumerationItemContext.IDENTIFIER() != null) {
                    additionalFieldsList.add(enumerationItemContext.IDENTIFIER().getText());
                } else if (enumerationItemContext.namedNumber() != null) {
                    if (enumerationItemContext.namedNumber().definedValue() != null) {
                        throw new NotHandledCaseException();
                    } else {
                        additionalFieldsList.add(enumerationItemContext.namedNumber().IDENTIFIER().getText());
                    }
                } else {
                    throw new NotHandledCaseException();
                }
            });
        }
        return this;
    }

    @Override
    public final void encode(String name, BitArray s, FormatReader reader, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        doEncode(s, reader, reader.stringValue(name));
    }

    public abstract void doEncode(BitArray s, FormatReader reader, String value) throws IOException;

    @Override
    public final void decode(String name, BitInputStream s, FormatWriter writer, TranslatorContext translatorContext, List<String> parameters) throws NotHandledCaseException, IOException {
        writer.stringValue(name, doDecode(s, writer));
    }

    public abstract String doDecode(BitInputStream s, FormatWriter writer) throws IOException;

    @Override
    public String toString() {
        return "AbstractEnumeratedTranslator{"
                + "fieldList=" + fieldList
                + ", exceptionSpec=" + exceptionSpec
                + ", addtionnalfieldList=" + additionalFieldsList
                + '}';
    }
}
