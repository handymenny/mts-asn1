// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.constraint;

import it.smartphonecombo.uecapabilityparser.asn1.registry.MainRegistry;

import java.math.BigInteger;

/**
 * Use when (value1..value2) without SIZE keyword appear X.680 51.4
 */
public class ValueRangeConstraint extends AbstractRangeConstraint {

    ValueRangeConstraint(MainRegistry mainRegistry) {
        super(mainRegistry);
    }

    BigInteger getLowerRange() {
        if (arelbNumber) {
            return new BigInteger(lowerBound);
        } else {
            return new BigInteger(mainRegistry.getConstantFromName(lowerBound).getValue());
        }
    }

    BigInteger getUpperRange() {
        if (null == upperBound) {
            return null;
        }
        if (areubNumber) {
            return new BigInteger(upperBound);
        } else {
            return new BigInteger(mainRegistry.getConstantFromName(upperBound).getValue());
        }
    }
}
