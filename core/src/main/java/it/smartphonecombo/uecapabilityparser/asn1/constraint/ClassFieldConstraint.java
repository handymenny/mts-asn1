// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.constraint;

/**
 * Use within sequence to store target translator of an object set
 */
class ClassFieldConstraint extends AbstractConstraint {
    private String objectSetName;
    private String targetComponent;

    public ClassFieldConstraint(String objectSetName, String targetComponent) {
        this.objectSetName = objectSetName;
        this.targetComponent = targetComponent;
    }

    public String getObjectSetName() {
        return objectSetName;
    }

    public String getTargetComponent() {
        return targetComponent;
    }

    @Override
    public String toString() {
        return "ClassFieldConstraint{" +
                "objectSetName='" + objectSetName + '\'' +
                ", targetComponent='" + targetComponent + '\'' +
                '}';
    }
}