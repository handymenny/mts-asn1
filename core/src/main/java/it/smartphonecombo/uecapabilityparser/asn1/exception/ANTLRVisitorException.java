// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.exception;

public class ANTLRVisitorException extends RuntimeException {
    public ANTLRVisitorException() {
        super();
    }

    public ANTLRVisitorException(String erroMessage) {
        super(erroMessage);
    }
}
