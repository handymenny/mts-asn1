// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1;

import java.util.HashMap;

public class TranslatorContext {
    private HashMap<String, String> fields = new HashMap<>();

    public void put(String key, String value) {
        fields.put(key, value);
    }

    public String get(String key) {
        return fields.get(key);
    }
}
