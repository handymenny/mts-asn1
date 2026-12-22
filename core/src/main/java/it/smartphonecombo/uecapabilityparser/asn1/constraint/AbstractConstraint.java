// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.constraint;

public abstract class AbstractConstraint {
    private boolean isExtensible = false;

    public boolean isExtensible() {
        return isExtensible;
    }

    public void setExtensible(boolean extensible) {
        isExtensible = extensible;
    }
}
