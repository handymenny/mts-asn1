// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.constraint;

import it.smartphonecombo.uecapabilityparser.asn1.registry.MainRegistry;

import java.math.BigInteger;
import java.util.Map;

public class SingleValueConstraint extends AbstractConstraint {
    private String value;
    private boolean isNumber;
    private MainRegistry mainRegistry;

    /**
     * Use when only a number/identifier appear in a constraint X.680 51.2.1
     *
     * @param mainRegistry main registry
     */
    public SingleValueConstraint(MainRegistry mainRegistry) {
        this.mainRegistry = mainRegistry;
    }

    public BigInteger getValue() {
        if (null == value) {
            return null;
        }
        if (isNumber) {
            return new BigInteger(value);
        } else {
            return new BigInteger(mainRegistry.getConstantFromName(value).getValue());
        }
    }

    public void setValue(String value, boolean isNumber) {
        if (null != this.value) {
            throw new RuntimeException("Multiple value assigned in the same SingleValueConstraint");
        }
        this.value = value;
        this.isNumber = isNumber;
    }

    public void updateValue(Map<String, String> registry) {
        if (isNumber) {
            return;
        }
        for (String key : registry.keySet()) {
            if (key.equals(value)) {
                value = registry.get(key);
            }
        }
    }
}
