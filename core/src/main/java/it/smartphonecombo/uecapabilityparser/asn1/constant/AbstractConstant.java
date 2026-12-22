// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.constant;

public abstract class AbstractConstant {
    protected String value;

    public AbstractConstant init(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return value;
    }
}
