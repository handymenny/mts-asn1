// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.visitor;

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Parser;
import it.smartphonecombo.uecapabilityparser.asn1.ASN1ParserBaseVisitor;
import it.smartphonecombo.uecapabilityparser.asn1.registry.MainRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class TopLevelVisitor extends ASN1ParserBaseVisitor<Object> {
    private static Logger logger = LoggerFactory.getLogger(TopLevelVisitor.class.getSimpleName());
    protected MainRegistry mainRegistry;

    public TopLevelVisitor(MainRegistry mainRegistry) {
        this.mainRegistry = mainRegistry;
    }

    @Override
    public Object visitAssignment(ASN1Parser.AssignmentContext ctx) {
        mainRegistry.addAssignment(ctx);
        return null;
    }
}