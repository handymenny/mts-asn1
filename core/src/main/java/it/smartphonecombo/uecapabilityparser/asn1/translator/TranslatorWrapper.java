// Copyright (c) 2023 Andrea Mennillo
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.translator;

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Parser;
import it.smartphonecombo.uecapabilityparser.asn1.BitArray;
import it.smartphonecombo.uecapabilityparser.asn1.BitInputStream;
import it.smartphonecombo.uecapabilityparser.asn1.TranslatorContext;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatReader;
import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatWriter;

import java.util.List;
import java.util.Map;

public class TranslatorWrapper extends AbstractTranslator {
  private AbstractTranslator translator;

  public TranslatorWrapper() {

  }

  public TranslatorWrapper(AbstractTranslator translator) {
    this.translator = translator;
  }

  public AbstractTranslator getTranslator() {
    return translator;
  }

  public void setTranslator(AbstractTranslator translator) {
    this.translator = translator;
  }

  public String getName() {
    if (translator != null) {
      return translator.getName();
    }
    return null;
  }

  public void setName(String name) {
    if (translator != null) {
      translator.setName(name);
    }
  }

  protected void addParameters(ASN1Parser.ParameterListContext parameterListContext) {
    if (translator != null) {
      translator.addParameters(parameterListContext);
    }
  }

  public List<String> getParameters() {
    if (translator != null) {
      return translator.getParameters();
    }
    return null;
  }

  public void encode(String name, BitArray s, FormatReader reader, TranslatorContext translatorContext, List<String> parameters) throws Exception {
    if (translator != null) {
      translator.encode(name, s, reader, translatorContext, parameters);
    }
  }

  public void decode(String name, BitInputStream s, FormatWriter writer, TranslatorContext translatorContext, List<String> parameters) throws Exception {
    if (translator != null) {
      translator.decode(name, s, writer, translatorContext, parameters);
    }
  }

  protected Map<String, String> getRegister(List<String> values) {
    if (translator != null) {
      return translator.getRegister(values);
    }
    return null;
  }
}