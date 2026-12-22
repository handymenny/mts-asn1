// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.constraint;

import it.smartphonecombo.uecapabilityparser.asn1.registry.MainRegistry;

import java.util.Map;

/**
 * Abstract class for SizeConstraint and ValueRangeCosntraint
 */
public abstract class AbstractRangeConstraint extends AbstractConstraint {
    String lowerBound;
    String upperBound;
    boolean arelbNumber;
    boolean areubNumber;
    protected MainRegistry mainRegistry;

    AbstractRangeConstraint(MainRegistry mainRegistry) {
        this.mainRegistry = mainRegistry;
    }


    void setLowerBound(String lower_bound, boolean isNumber) {
        if (this.lowerBound != null) {
            throw new RuntimeException();
        }
        this.lowerBound = lower_bound;
        this.arelbNumber = isNumber;
    }

    void setUpperBound(String upper_bound, boolean isNumber) {
        if (this.upperBound != null) {
            throw new RuntimeException();
        }
        this.upperBound = upper_bound;
        this.areubNumber = isNumber;
    }

    void updateValue(Map<String, String> registry) {
        if (arelbNumber && areubNumber) {
            return;
        }
        for (String key : registry.keySet()) {
            if (key.equals(lowerBound)) {
                lowerBound = registry.get(key);
            }
            if (key.equals(upperBound)) {
                upperBound = registry.get(key);
            }
        }
    }

    @Override
    public String toString() {
        return "SizeConstraint{" +
                "lowerBound=" + lowerBound +
                ", upperBound=" + upperBound +
                '}';
    }
}
