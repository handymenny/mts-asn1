// Copyright (c) 2019 Ericsson
// SPDX-License-Identifier: MIT

package it.smartphonecombo.uecapabilityparser.asn1.factory;

import it.smartphonecombo.uecapabilityparser.asn1.translator.*;

public abstract class AbstractTranslatorFactory {

    public abstract AbstractBitStringTranslator bitStringTranslator();

    public abstract AbstractBooleanTranslator booleanTranslator();

    public abstract AbstractChoiceTranslator choiceTranslator();

    public abstract AbstractEnumeratedTranslator enumeratedTranslator();

    public abstract AbstractIntegerTranslator integerTranslator();

    public NullTranslator nullTranslator() {
        return new NullTranslator();
    }

    public abstract AbstractOctetStringTranslator octetStringTranslator();

    public abstract AbstractObjectClassFieldTranslator objectClassFieldTypeTranslator();

    public abstract AbstractRealTranslator realTranslator();

    public abstract AbstractRestrictedCharacterStringTranslator characterStringTranslator();

    public abstract AbstractSequenceOfTranslator sequenceOfTranslator();

    public abstract AbstractSequenceTranslator sequenceTranslator();

    public abstract AbstractObjectIdentifierTranslator objectIdentifierTranslator();
}
