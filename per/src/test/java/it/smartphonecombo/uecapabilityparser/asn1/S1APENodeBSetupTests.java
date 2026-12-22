// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Collections;

public class S1APENodeBSetupTests extends AbstractTests {

  @BeforeAll
  static void init() {
    try {
      asn1Translator = new ASN1Translator(new PERTranslatorFactoryKT(true), Collections.singletonList(S1APENodeBSetupTests.class.getResourceAsStream("/grammar/S1AP/S1AP.asn")));
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @Test
  void testS1SetupRequest() throws Exception {
    test("S1AP-PDU", "/data/S1AP/eNodeB_Setup/S1SetupRequest/S1SetupRequest.bin", "/data/S1AP/eNodeB_Setup/S1SetupRequest/S1SetupRequest.json", "/data/S1AP/eNodeB_Setup/S1SetupRequest/S1SetupRequest.xml");
  }

  @Test
  void testS1SetupResponse() throws Exception {
    test("S1AP-PDU", "/data/S1AP/eNodeB_Setup/S1SetupResponse/S1SetupResponse.bin", "/data/S1AP/eNodeB_Setup/S1SetupResponse/S1SetupResponse.json", "/data/S1AP/eNodeB_Setup/S1SetupResponse/S1SetupResponse.xml");
  }

}
