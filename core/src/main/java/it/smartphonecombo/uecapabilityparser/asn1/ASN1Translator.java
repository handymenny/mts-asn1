// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1;

import it.smartphonecombo.uecapabilityparser.asn1.factory.AbstractTranslatorFactory;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatReader;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatWriter;
import it.smartphonecombo.uecapabilityparser.asn1.registry.MainRegistry;
import it.smartphonecombo.uecapabilityparser.asn1.visitor.TopLevelVisitor;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.atn.PredictionMode;
import org.antlr.v4.runtime.tree.ParseTree;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

public class ASN1Translator {
    private final Logger logger = LoggerFactory.getLogger(ASN1Translator.class.getSimpleName());
    private final MainRegistry registry;

    public ASN1Translator(AbstractTranslatorFactory factory, List<InputStream> stream) throws IOException {
        registry = new MainRegistry(factory);
        for (InputStream inputStream : stream) {
            ParseTree tree = parseTreeFromStream(inputStream);
            beginVisit(tree);
        }
    }

    public static ASN1Translator fromExternalTrees(AbstractTranslatorFactory factory, List<ParseTree> trees) {
        ASN1Translator translator = null;
        try {
            translator = new ASN1Translator(factory, Collections.emptyList());
            // add external trees
            for (ParseTree tree : trees) {
                translator.beginVisit(tree);
            }
        } catch (IOException ignored) {
            // ignore
        }

        return translator;
    }

    private ASN1Parser.ModuleDefinitionContext parseTreeFromStream(InputStream stream) throws IOException {
        CharStream inputStream = CharStreams.fromStream(stream);
        ASN1Lexer asn1Lexer = new ASN1Lexer(inputStream);
        CommonTokenStream commonTokenStream = new CommonTokenStream(asn1Lexer);
        ASN1Parser asn1Parser = new ASN1Parser(commonTokenStream);
        asn1Parser.getInterpreter().setPredictionMode(PredictionMode.SLL);
        return asn1Parser.moduleDefinition();
    }

    public void encode(String string, BitArray bitArray, FormatReader formatReader) throws Exception {
        registry.getTranslatorFromName(string).encode(string, bitArray, formatReader, null);
    }

    public void decode(String str, InputStream stream, FormatWriter formatWriter) throws Exception {
        registry.getTranslatorFromName(str).decode(str, new BitInputStream(stream), formatWriter, null);
    }

    private void beginVisit(ParseTree tree) {
        new TopLevelVisitor(registry).visit(tree);
    }

    public void parseTranslators() {
        registry.parseConstants();
        registry.parseTranslators();
        registry.parseClassHandler();
        registry.parseClassObject();
        registry.parseClassObjectSet();
        if (!registry.checkIndexingRegistry()) {
            //Use debugger : registry -> indexingRegistry to see what's left
            throw new RuntimeException("IndexingRegistry isn't empty !");
        }
    }
}
