// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.constraint;

import it.smartphonecombo.uecapabilityparser.asn1.registry.MainRegistry;

import java.math.BigInteger;

/**
 * Use when SIZE keyword appears X.680 51.5
 */
class SizeConstraint extends AbstractRangeConstraint {

    SizeConstraint(MainRegistry mainRegistry) {
        super(mainRegistry);
    }

    BigInteger getLowerBound() {
        if (arelbNumber) {
            return new BigInteger(lowerBound);
        } else {
            return new BigInteger(mainRegistry.getConstantFromName(lowerBound).getValue());
        }
    }

    BigInteger getUpperBound() {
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
