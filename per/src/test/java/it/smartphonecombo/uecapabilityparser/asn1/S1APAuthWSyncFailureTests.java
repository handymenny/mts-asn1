// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Collections;

public class S1APAuthWSyncFailureTests extends AbstractTests {

  @BeforeAll
  static void init() {
    try {
      asn1Translator = new ASN1Translator(new PERTranslatorFactoryKT(true), Collections.singletonList(S1APAuthWSyncFailureTests.class.getResourceAsStream("/grammar/S1AP/S1AP.asn")));
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @Test
  void testInitialUEMessage() throws Exception {
    test("S1AP-PDU", "/data/S1AP/auth_w_sync_failure/InitialUEMessage/InitialUEMessage.bin", "/data/S1AP/auth_w_sync_failure/InitialUEMessage/InitialUEMessage.json", "/data/S1AP/auth_w_sync_failure/InitialUEMessage/InitialUEMessage.xml");
  }

  @Test
  void testDownlinkNASTransport() throws Exception {
    test("S1AP-PDU", "/data/S1AP/auth_w_sync_failure/DownlinkNASTransport/DownlinkNASTransport.bin", "/data/S1AP/auth_w_sync_failure/DownlinkNASTransport/DownlinkNASTransport.json", "/data/S1AP/auth_w_sync_failure/DownlinkNASTransport/DownlinkNASTransport.xml");
  }

  @Test
  void testUplinkNASTransport() throws Exception {
    test("S1AP-PDU", "/data/S1AP/auth_w_sync_failure/UplinkNASTransport/UplinkNASTransport.bin", "/data/S1AP/auth_w_sync_failure/UplinkNASTransport/UplinkNASTransport.json", "/data/S1AP/auth_w_sync_failure/UplinkNASTransport/UplinkNASTransport.xml");
  }

  @Test
  void testDownlinkNASTransport2() throws Exception {
    test("S1AP-PDU", "/data/S1AP/auth_w_sync_failure/DownlinkNASTransport2/DownlinkNASTransport2.bin", "/data/S1AP/auth_w_sync_failure/DownlinkNASTransport2/DownlinkNASTransport2.json", "/data/S1AP/auth_w_sync_failure/DownlinkNASTransport2/DownlinkNASTransport2.xml");
  }

  @Test
  void testUplinkNASTransport2() throws Exception {
    test("S1AP-PDU", "/data/S1AP/auth_w_sync_failure/UplinkNASTransport2/UplinkNASTransport2.bin", "/data/S1AP/auth_w_sync_failure/UplinkNASTransport2/UplinkNASTransport2.json", "/data/S1AP/auth_w_sync_failure/UplinkNASTransport2/UplinkNASTransport2.xml");
  }
}
