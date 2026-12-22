// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1;

import it.smartphonecombo.uecapabilityparser.asn1.factory.FormatWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.math.BigDecimal;
import java.math.BigInteger;

public class XMLFormatWriter implements FormatWriter {
    private Document document;
    private Element currentNode;
    private Logger logger = LoggerFactory.getLogger(XMLFormatWriter.class.getSimpleName());

    public XMLFormatWriter() throws ParserConfigurationException {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        dbf.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        dbf.setXIncludeAware(false);
        dbf.setExpandEntityReferences(false);
        document = dbf.newDocumentBuilder().newDocument();
        currentNode = null;
    }

    private Element createNewElement(String name, boolean isValueElement) {
        Element newElement;
        if (null == name) {
            newElement = document.createElement(currentNode.getTagName());
        } else {
            newElement = document.createElement(name);
        }

        if (null == currentNode) {
            document.appendChild(newElement);
        } else {
            currentNode.appendChild(newElement);
        }

        if (!isValueElement) {
            currentNode = newElement;
        }

        return newElement;
    }

    @Override
    public void enterObject(String name) {
        logger.trace("Enter object {}", name);
        createNewElement(name, false);
    }

    @Override
    public void leaveObject(String name) {
        Node parent = currentNode.getParentNode();
        if (parent instanceof Element) {
            currentNode = (Element) parent;
        } else {
            currentNode = null;
        }
    }

    @Override
    public void enterArray(String name) {
        logger.trace("Enter array {}", name);
        createNewElement(name, false);
    }

    @Override
    public void leaveArray(String name) {
        Node parent = currentNode.getParentNode();
        if (parent instanceof Element) {
            currentNode = (Element) parent;
        } else {
            currentNode = null;
        }
    }

    @Override
    public void stringValue(String name, String value) {
        createNewElement(name, true).setTextContent(value);
    }

    @Override
    public void booleanValue(String name, boolean value) {
        createNewElement(name, true).setTextContent(Boolean.toString(value));
    }

    @Override
    public void intValue(String name, BigInteger value, String namedValue) {
        createNewElement(name, true).setTextContent(value.toString());
    }

    @Override
    public void realValue(String name, BigDecimal value) {
        createNewElement(name, true).setTextContent(value.toString());
    }

    @Override
    public void bytesValue(String name, byte[] value) {
        createNewElement(name, true).setTextContent(FormatWriter.bytesToHex(value));
    }

    @Override
    public void bitsValue(String name, String value) {
        createNewElement(name, true).setTextContent(value);
    }

    @Override
    public void nullValue(String name) {
        createNewElement(name, true).setAttribute("isNull", "true");
    }

    public Element getResult() {
        return document.getDocumentElement();
    }
}
