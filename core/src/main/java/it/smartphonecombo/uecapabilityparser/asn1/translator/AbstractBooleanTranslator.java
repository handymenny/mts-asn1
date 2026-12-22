// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.translator;

import it.smartphonecombo.uecapabilityparser.asn1.BitArray;
import it.smartphonecombo.uecapabilityparser.asn1.BitInputStream;
import it.smartphonecombo.uecapabilityparser.asn1.TranslatorContext;
import it.smartphonecombo.uecapabilityparser.asn1.exception.NotHandledCaseException;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatReader;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatWriter;

import java.io.IOException;
import java.util.List;

public abstract class AbstractBooleanTranslator extends AbstractTranslator {

    @Override
    public final void encode(String name, BitArray s, FormatReader reader, TranslatorContext translatorContext, List<String> parameters) throws Exception {
        doEncode(s, reader.booleanValue(name));
    }

    public abstract void doEncode(BitArray s, boolean value) throws IOException;

    @Override
    public final void decode(String name, BitInputStream s, FormatWriter writer, TranslatorContext translatorContext, List<String> parameters) throws NotHandledCaseException, IOException {
        writer.booleanValue(name, doDecode(s));
    }

    public abstract boolean doDecode(BitInputStream s) throws IOException;

    @Override
    public String toString() {
        return "AbstractBooleanTranslator{}";
    }
}
