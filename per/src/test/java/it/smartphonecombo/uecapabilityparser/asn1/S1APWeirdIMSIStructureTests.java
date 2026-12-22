// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Collections;

public class S1APWeirdIMSIStructureTests extends AbstractTests {

  @BeforeAll
  static void init() {
    try {
      asn1Translator = new ASN1Translator(new PERTranslatorFactoryKT(true), Collections.singletonList(S1APWeirdIMSIStructureTests.class.getResourceAsStream("/grammar/S1AP/S1AP.asn")));
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @Test
  void testInitialUEMessage() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/InitialUEMessage/InitialUEMessage.bin", "/data/S1AP/weird_imsi_structure/InitialUEMessage/InitialUEMessage.json", "/data/S1AP/weird_imsi_structure/InitialUEMessage/InitialUEMessage.xml");
  }

  @Test
  void testDownlinkNASTransport() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/DownlinkNASTransport/DownlinkNASTransport.bin", "/data/S1AP/weird_imsi_structure/DownlinkNASTransport/DownlinkNASTransport.json", "/data/S1AP/weird_imsi_structure/DownlinkNASTransport/DownlinkNASTransport.xml");
  }

  @Test
  void testUEContextReleaseCommand() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/UEContextReleaseCommand/UEContextReleaseCommand.bin", "/data/S1AP/weird_imsi_structure/UEContextReleaseCommand/UEContextReleaseCommand.json", "/data/S1AP/weird_imsi_structure/UEContextReleaseCommand/UEContextReleaseCommand.xml");
  }

  @Test
  void testUEContextReleaseComplete() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/UEContextReleaseComplete/UEContextReleaseComplete.bin", "/data/S1AP/weird_imsi_structure/UEContextReleaseComplete/UEContextReleaseComplete.json", "/data/S1AP/weird_imsi_structure/UEContextReleaseComplete/UEContextReleaseComplete.xml");
  }

  @Test
  void testInitialUEMessage2() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/InitialUEMessage2/InitialUEMessage2.bin", "/data/S1AP/weird_imsi_structure/InitialUEMessage2/InitialUEMessage2.json", "/data/S1AP/weird_imsi_structure/InitialUEMessage2/InitialUEMessage2.xml");
  }

  @Test
  void testDownlinkNASTransport2() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/DownlinkNASTransport2/DownlinkNASTransport2.bin", "/data/S1AP/weird_imsi_structure/DownlinkNASTransport2/DownlinkNASTransport2.json", "/data/S1AP/weird_imsi_structure/DownlinkNASTransport2/DownlinkNASTransport2.xml");
  }

  @Test
  void testUEContextReleaseCommand2() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/UEContextReleaseCommand2/UEContextReleaseCommand2.bin", "/data/S1AP/weird_imsi_structure/UEContextReleaseCommand2/UEContextReleaseCommand2.json", "/data/S1AP/weird_imsi_structure/UEContextReleaseCommand2/UEContextReleaseCommand2.xml");
  }

  @Test
  void testUEContextReleaseComplete2() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/UEContextReleaseComplete2/UEContextReleaseComplete2.bin", "/data/S1AP/weird_imsi_structure/UEContextReleaseComplete2/UEContextReleaseComplete2.json", "/data/S1AP/weird_imsi_structure/UEContextReleaseComplete2/UEContextReleaseComplete2.xml");
  }

  @Test
  void testInitialUEMessage3() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/InitialUEMessage3/InitialUEMessage3.bin", "/data/S1AP/weird_imsi_structure/InitialUEMessage3/InitialUEMessage3.json", "/data/S1AP/weird_imsi_structure/InitialUEMessage3/InitialUEMessage3.xml");
  }

  @Test
  void testDownlinkNASTransport3() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/DownlinkNASTransport3/DownlinkNASTransport3.bin", "/data/S1AP/weird_imsi_structure/DownlinkNASTransport3/DownlinkNASTransport3.json", "/data/S1AP/weird_imsi_structure/DownlinkNASTransport3/DownlinkNASTransport3.xml");
  }

  @Test
  void testUEContextReleaseCommand3() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/UEContextReleaseCommand3/UEContextReleaseCommand3.bin", "/data/S1AP/weird_imsi_structure/UEContextReleaseCommand3/UEContextReleaseCommand3.json", "/data/S1AP/weird_imsi_structure/UEContextReleaseCommand3/UEContextReleaseCommand3.xml");
  }

  @Test
  void testUEContextReleaseComplete3() throws Exception {
    test("S1AP-PDU", "/data/S1AP/weird_imsi_structure/UEContextReleaseComplete3/UEContextReleaseComplete3.bin", "/data/S1AP/weird_imsi_structure/UEContextReleaseComplete3/UEContextReleaseComplete3.json", "/data/S1AP/weird_imsi_structure/UEContextReleaseComplete3/UEContextReleaseComplete3.xml");
  }
}
