// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Collections;

class SampleTests extends AbstractTests {

  @BeforeAll
  static void init() {
    try {
      asn1Translator = new ASN1Translator(new PERTranslatorFactoryKT(true),
              Collections.singletonList(SampleTests.class.getResourceAsStream("/grammar/sample/examplev2.asn")));
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @Test
  void parseSampleGrammar() {
    testParsingANTLR();
  }

  @Test
  void testSample() throws Exception {
    test("Message", "/data/sample/sample.bin", "/data/sample/sample.json", "/data/sample/sample.xml");
  }
}
