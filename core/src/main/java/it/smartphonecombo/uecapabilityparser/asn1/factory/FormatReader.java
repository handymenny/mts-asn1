// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.factory;

import java.math.BigInteger;
import java.util.List;

public interface FormatReader {

    void enterObject(String name);

    void leaveObject(String name);

    int enterArray(String name);

    void leaveArray(String name);

    boolean booleanValue(String name);

    String bitsValue(String name);

    String bytesValue(String name);

    BigInteger intValue(String name);

    List<String> fieldsValue();

    String stringValue(String name);

    String printCurrentnode();
}
