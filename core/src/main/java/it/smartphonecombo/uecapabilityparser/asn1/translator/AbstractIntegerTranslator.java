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
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;

public abstract class AbstractIntegerTranslator extends AbstractTranslator {
    protected Constraints constraints;
    protected HashMap<BigInteger, String> namedNumbers = new HashMap<>();

    public AbstractTranslator init(MainRegistry mainRegistry, ASN1Parser.IntegerTypeContext integerTypeContext, List<ASN1Parser.ConstraintContext> constraintContext) throws NotHandledCaseException {
        if (integerTypeContext.namedNumberList() != null) {
            for (ASN1Parser.NamedNumberContext namedNumberContext : integerTypeContext.namedNumberList().namedNumber()) {
                if (namedNumberContext.signedNumber() != null) {
                    namedNumbers.put(new BigInteger(namedNumberContext.signedNumber().getText()), namedNumberContext.IDENTIFIER().getText());
                } else {
                    throw new NotHandledCaseException();
                }
            }
        }
        if (constraintContext.size() > 1) {
            throw new NotHandledCaseException("sizeConstraint " + constraintContext.toString());
        } else if (constraintContext.size() == 0) {
            return this;
        }
        if (constraintContext.get(0) != null) {
            constraints = new Constraints(mainRegistry);
            constraints.addConstraint(constraintContext.get(0));
        }
        return this;
    }

    @Override
    public final void encode(String name, BitArray s, FormatReader reader, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        BigInteger value = reader.intValue(name);
        if (null != translatorContext) {
            translatorContext.put(name, value.toString());
        }
        doEncode(s, value);
    }

    public abstract void doEncode(BitArray s, BigInteger value) throws IOException;

    @Override
    public final void decode(String name, BitInputStream s, FormatWriter writer, TranslatorContext translatorContext, List<String> parameters) throws NotHandledCaseException, IOException {
        BigInteger bigInteger = doDecode(s);
        if (null != translatorContext) {
            translatorContext.put(name, bigInteger.toString());
        }
        String namedNumber = namedNumbers.get(bigInteger);
        writer.intValue(name, bigInteger, namedNumber);
    }

    public abstract BigInteger doDecode(BitInputStream s) throws NotHandledCaseException, IOException;

    @Override
    public String toString() {
        return "AbstractIntegerTranslator{" +
                "constraints=" + constraints +
                '}';
    }
}