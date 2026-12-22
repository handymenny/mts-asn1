// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Collections;

class S1APTests extends AbstractTests {

  @BeforeAll
  static void init() {
    try {
      asn1Translator = new ASN1Translator(new PERTranslatorFactoryKT(true), Collections.singletonList(S1APTests.class.getResourceAsStream("/grammar/S1AP/S1AP.asn")));
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @Test
  void parseS1APGrammar() {
    testParsingANTLR();
  }

  @Test
  void testS1AP1() throws Exception {
    test("S1AP-PDU", "/data/S1AP/InitialContextSetup/InitialContextSetupRequest/S1AP-1.bin", "/data/S1AP/InitialContextSetup/InitialContextSetupRequest/S1AP-1.json", "/data/S1AP/InitialContextSetup/InitialContextSetupRequest/S1AP-1.xml");
  }

  @Test
  void testS1AP2() throws Exception {
    test("S1AP-PDU", "/data/S1AP/InitialContextSetup/InitialContextSetupResponse/S1AP-2.bin", "/data/S1AP/InitialContextSetup/InitialContextSetupResponse/S1AP-2.json", "/data/S1AP/InitialContextSetup/InitialContextSetupResponse/S1AP-2.xml");
  }

  @Test
  void testS1AP3() throws Exception {
    test("S1AP-PDU", "/data/S1AP/id-E-RABModify/E-RABModifyRequest/E-RABModifyRequest.bin", "/data/S1AP/id-E-RABModify/E-RABModifyRequest/E-RABModifyRequest.json", "/data/S1AP/id-E-RABModify/E-RABModifyRequest/E-RABModifyRequest.xml");
  }

  @Test
  void testS1AP4() throws Exception {
    test("S1AP-PDU", "/data/S1AP/id-E-RABModify/E-RABModifyResponse/E-RABModifyResponse.bin", "/data/S1AP/id-E-RABModify/E-RABModifyResponse/E-RABModifyResponse.json", "/data/S1AP/id-E-RABModify/E-RABModifyResponse/E-RABModifyResponse.xml");
  }
}
