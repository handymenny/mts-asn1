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
import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractChoiceTranslator extends AbstractTranslator {

    protected List<Pair<String, AbstractTranslator>> fieldList = new ArrayList<>();
    protected List<Pair<String, AbstractTranslator>> extensionFieldList = new ArrayList<>();
    protected boolean optionalExtensionMarker = false;

    public AbstractTranslator init(MainRegistry mainRegistry, ASN1Parser.ChoiceTypeContext ctx) throws NotHandledCaseException {

        List<ASN1Parser.NamedTypeContext> namedTypeContexts = ctx.alternativeTypeLists().rootAlternativeTypeList().alternativeTypeList().namedType();
        namedTypeContexts.forEach(namedTypeContext -> {
            AbstractTranslator translator = mainRegistry.getTranslator(namedTypeContext.asnType());
            fieldList.add(new Pair<>(namedTypeContext.IDENTIFIER().getText(), translator));
        });

        if (ctx.alternativeTypeLists().extensionAndException() != null) {
            optionalExtensionMarker = true;
            if (ctx.alternativeTypeLists().extensionAndException().exceptionSpec() != null) {
                throw new NotHandledCaseException();
            }
            if (ctx.alternativeTypeLists().extensionAdditionAlternatives().extensionAdditionAlternativesList() != null) {
                ctx.alternativeTypeLists().extensionAdditionAlternatives().extensionAdditionAlternativesList().extensionAdditionAlternative().forEach(extensionAdditionAlternativeContext -> {
                    if (extensionAdditionAlternativeContext.extensionAdditionAlternativesGroup() != null) {
                        extensionAdditionAlternativeContext.extensionAdditionAlternativesGroup().alternativeTypeList().namedType().forEach(namedTypeContext -> {
                            // do nothing
                            logger.warn("Not Handled case: extensionAdditionAlternativesGroup {}", namedTypeContext.IDENTIFIER().getText());
                        });
                    } else {
                        AbstractTranslator translator = mainRegistry.getTranslator(extensionAdditionAlternativeContext.namedType().asnType());
                        extensionFieldList.add(new Pair<>(extensionAdditionAlternativeContext.namedType().IDENTIFIER().getText(), translator));
                    }
                });
                if (ctx.alternativeTypeLists().optionalExtensionMarker() != null) {
                    if (ctx.alternativeTypeLists().optionalExtensionMarker().ELLIPSIS() != null) {
                        optionalExtensionMarker = true;
                    }
                }
            }
        }
        return this;
    }

    @Override
    public final void encode(String name, BitArray s, FormatReader reader, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        reader.enterObject(name);
        doEncode(s, reader, reader.fieldsValue().get(0));
        reader.leaveObject(name);
    }

    public abstract void doEncode(BitArray s, FormatReader reader, String choiceValue) throws Exception;

    @Override
    public void decode(String name, BitInputStream s, FormatWriter writer, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        writer.enterObject(name);
        try {
            doDecode(s, writer);
        } finally {
            writer.leaveObject(name);
        }
    }

    public abstract void doDecode(BitInputStream s, FormatWriter writer) throws Exception;

    @Override
    public String toString() {
        return "AbstractChoiceTranslator{"
                + "fieldList=" + fieldList
                + ", optionalExtensionMarker=" + optionalExtensionMarker
                + '}';
    }
}
