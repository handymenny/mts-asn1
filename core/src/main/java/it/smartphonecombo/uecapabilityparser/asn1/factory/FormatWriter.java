// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.factory;


import java.math.BigDecimal;
import java.math.BigInteger;

public interface FormatWriter {

    static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }

    void enterObject(String name);

    void leaveObject(String name);

    void enterArray(String name);

    void leaveArray(String name);

    void stringValue(String name, String value);

    void booleanValue(String name, boolean value);

    void realValue(String name, BigDecimal value);

    void bytesValue(String name, byte[] value);

    void intValue(String name, BigInteger value, String namedValue);

    void nullValue(String name);

    void bitsValue(String name, String value);
}
