// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.exception;

public class NotHandledCaseException extends RuntimeException {

    public NotHandledCaseException() {
        super();
    }

    public NotHandledCaseException(String string) {
        super(string);
    }
}
