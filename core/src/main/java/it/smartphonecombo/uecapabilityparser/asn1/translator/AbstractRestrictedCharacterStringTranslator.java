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

import java.io.IOException;
import java.util.List;

public abstract class AbstractRestrictedCharacterStringTranslator extends AbstractTranslator {
    protected Constraints constraints;
    protected boolean isknownMultiplierCharacterStringType = false;
    protected MainRegistry mainRegistry;
    protected KnownMultiplierCharacterString knownMultiplierCharacterString;

    public AbstractRestrictedCharacterStringTranslator init(MainRegistry mainRegistry, ASN1Parser.CharacterStringTypeContext characterStringTypeContext, List<ASN1Parser.ConstraintContext> constraintContexts) {
        this.mainRegistry = mainRegistry;
        if (characterStringTypeContext.restrictedCharacterStringType() != null) {
            constraints = new Constraints(mainRegistry);
            if (!constraintContexts.isEmpty()) {
                constraints.addConstraint(constraintContexts.get(0));
                if (!constraints.hasSizeConstraint()) {
                    throw new NotHandledCaseException();
                }
            }
            isknownMultiplierCharacterStringType = true;
            // VisibleString is encoded with the same number of bits per character
            knownMultiplierCharacterString = KnownMultiplierCharacterString.PrintableString;
        } else {
            throw new NotHandledCaseException();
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

    protected enum KnownMultiplierCharacterString {
        PrintableString(32, 122, 7, 8);

        private final int lb;
        private final int ub;
        private final int b;
        private final int b2;

        KnownMultiplierCharacterString(int lb, int ub, int b, int b2) {
            this.lb = lb;
            this.ub = ub;
            this.b = b;
            this.b2 = b2;
        }

        public int getLb() {
            return lb;
        }

        public int getUb() {
            return ub;
        }

        public int getB() {
            return b;
        }

        public int getB2() {
            return b2;
        }
    }
}
