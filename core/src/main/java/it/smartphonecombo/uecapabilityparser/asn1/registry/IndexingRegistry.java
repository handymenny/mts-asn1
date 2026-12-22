// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.registry;

import it.smartphonecombo.uecapabilityparser.asn1.ASN1Parser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Use to store context from .asn files which is parse with TopLevelVisitor
 */
class IndexingRegistry {
    private final static Logger LOG = LoggerFactory.getLogger(IndexingRegistry.class.getSimpleName());
    
    private Map<String, ASN1Parser.ValueAssignmentContext> valueIndexingRegistry = new ConcurrentHashMap<>();
    private Map<String, ASN1Parser.TypeAssignmentContext> typeIndixingRegistry = new ConcurrentHashMap<>();
    private Map<String, ASN1Parser.ParameterizedAssignmentContext> parameterizedIndixingregistry = new ConcurrentHashMap<>();
    private Map<String, ASN1Parser.ObjectClassAssignmentContext> objectClassIndexingRegistry = new ConcurrentHashMap<>();
    private Map<String, ASN1Parser.ObjectAssignmentContext> objectAssignmentContextHashMap = new ConcurrentHashMap<>();

    void addAssignment(ASN1Parser.AssignmentContext assignmentContext) {
        if (null != assignmentContext.valueAssignment()) {
            valueIndexingRegistry.put(assignmentContext.IDENTIFIER().getText(), assignmentContext.valueAssignment());
        } else if (null != assignmentContext.typeAssignment()) {
            typeIndixingRegistry.put(assignmentContext.IDENTIFIER().getText(), assignmentContext.typeAssignment());
        } else if (null != assignmentContext.parameterizedAssignment()) {
            parameterizedIndixingregistry.put(assignmentContext.IDENTIFIER().getText(), assignmentContext.parameterizedAssignment());
        } else if (null != assignmentContext.objectAssignment()) {
            objectAssignmentContextHashMap.put(assignmentContext.IDENTIFIER().getText(), assignmentContext.objectAssignment());
        } else {
            objectClassIndexingRegistry.put(assignmentContext.IDENTIFIER().getText(), assignmentContext.objectClassAssignment());
        }
    }

    ASN1Parser.ValueAssignmentContext getConstantContext(String identifier) {
        LOG.trace("Parse " + identifier + " as a constant");
        return valueIndexingRegistry.remove(identifier);
    }

    ASN1Parser.TypeAssignmentContext getTranslatorContext(String identifier) {
        LOG.trace("Parse " + identifier + " as a translator");
        return typeIndixingRegistry.remove(identifier);
    }

    ASN1Parser.ParameterizedAssignmentContext getParameterizedAssignementContext(String identifier) {
        LOG.trace("Parse " + identifier + " as a parameterized assignment");
        return parameterizedIndixingregistry.remove(identifier);
    }

    ASN1Parser.ObjectAssignmentContext getObjectContext(String identifier) {
        LOG.trace("Parse " + identifier + " as an object");
        return objectAssignmentContextHashMap.remove(identifier);
    }

    ASN1Parser.ObjectClassAssignmentContext getClassHandlerContext(String identifier) {
        LOG.trace("Parse " + identifier + " as a class");
        return objectClassIndexingRegistry.remove(identifier);
    }

    /***** Use to pre-parse ASN.1 object *****/

    List<String> getConstantsIdentifier() {
        Iterator it = valueIndexingRegistry.keySet().iterator();
        List<String> arrayList = new ArrayList<>();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return arrayList;
    }

    List<String> getTranslatorsIdentifier() {
        Iterator it = typeIndixingRegistry.keySet().iterator();
        List<String> arrayList = new ArrayList<>();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return arrayList;
    }

    List<String> getParameterizedTranslatorsIdentifier() {
        Iterator it = parameterizedIndixingregistry.keySet().iterator();
        List<String> arrayList = new ArrayList<>();
        while (it.hasNext()) {
            String key = (String) it.next();
            if (parameterizedIndixingregistry.get(key).asnType() != null) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    List<String> getClassHandlersdentifier() {
        Iterator it = objectClassIndexingRegistry.keySet().iterator();
        List<String> arrayList = new ArrayList<>();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return arrayList;
    }

    List<String> getObjectSetAssignment() {
        Iterator it = parameterizedIndixingregistry.keySet().iterator();
        List<String> arrayList = new ArrayList<>();
        while (it.hasNext()) {
            String key = (String) it.next();
            if (parameterizedIndixingregistry.get(key).objectSet() != null) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    List<String> getObjectsContextdentifier() {
        Iterator it = objectAssignmentContextHashMap.keySet().iterator();
        List<String> arrayList = new ArrayList<>();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return arrayList;
    }

    /**
     * @return true if all contexts are consume, false otherwise
     */
    boolean checkRegistry() {
        return valueIndexingRegistry.isEmpty() && typeIndixingRegistry.isEmpty() && parameterizedIndixingregistry.isEmpty() && objectClassIndexingRegistry.isEmpty() && objectAssignmentContextHashMap.isEmpty();
    }
}
