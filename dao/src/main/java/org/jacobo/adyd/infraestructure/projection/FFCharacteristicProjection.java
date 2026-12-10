package org.jacobo.adyd.infraestructure.projection;

import org.jacobo.adyd.domain.model.SymbolTypeEnum;
import org.jacobo.adyd.domain.model.TypeValueEnum;

public interface FFCharacteristicProjection {

    Long getPlayerClassId();
    String getCharacteristicValue();
    SymbolTypeEnum getSymbol();
    Long getCharacteristicId();
    String getCharacteristicCode();
    String getCharacteristicName();
    TypeValueEnum getCharacteristicType();
    Boolean getBuiltIn();
    String getCharacteristicDescription();
    String getCharacteristicShortDescription();


}
