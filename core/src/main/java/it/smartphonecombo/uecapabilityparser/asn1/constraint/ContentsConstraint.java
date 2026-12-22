// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.constraint;

import it.smartphonecombo.uecapabilityparser.asn1.translator.AbstractTranslator;

/**
 * Use when CONTAINING keyword appears
 */
public class ContentsConstraint extends AbstractConstraint {
    private final AbstractTranslator contentTranslator;

    public ContentsConstraint(AbstractTranslator contentTranslator) {
        this.contentTranslator = contentTranslator;
    }

    public AbstractTranslator getContentTranslator() {
        return contentTranslator;
    }
}
