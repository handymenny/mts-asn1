// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.registry;


import java.util.HashMap;

public class ParsedRegistry<T> {
    private HashMap<String, T> registry = new HashMap<>();

    public HashMap<String, T> getRegistry() {
        return registry;
    }

    public synchronized void add(String identifier, T abstractTranslator) {
        registry.put(identifier, abstractTranslator);
    }

    public synchronized T get(String identifier) {
        return registry.get(identifier);
    }
}
