package org.jacobo.adyd.infraestructure.mapper;

import org.jacobo.adyd.domain.model.CharacteristicBuildInModel;
import org.jacobo.adyd.domain.model.CharacteristicModel;
import org.jacobo.adyd.infraestructure.entities.CharacteristicsEntity;
import org.jacobo.adyd.infraestructure.projection.FFCharacteristicProjection;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CharacteristicMapper {

    CharacteristicsEntity toEntity(CharacteristicModel characteristic);

    CharacteristicModel toCharacteristic(CharacteristicsEntity characteristicEntity);

    List<CharacteristicModel> toCharacteristicList(List<CharacteristicsEntity> characteristicEntities);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", ignore = true)
    CharacteristicModel copyValues(@MappingTarget CharacteristicModel it, CharacteristicModel model);


    @Mappings(
            value = {
                    @Mapping(target = "id", source = "characteristicId"),
                    @Mapping(target = "code", source = "characteristicCode"),
                    @Mapping(target = "name", source = "characteristicName"),
                    @Mapping(target = "description", source = "characteristicDescription"),
                    @Mapping(target = "value", source = "characteristicValue"),
                    @Mapping(target = "shortDescription", source = "characteristicShortDescription"),
                    @Mapping(target = "playerClassId", source = "playerClassId"),
                    @Mapping(target = "builtIn", source = "builtIn"),
                    @Mapping(target = "symbol", source = "symbol"),
                    @Mapping(target = "type", source = "characteristicType")
            }
    )
    CharacteristicModel toCharacteristic(FFCharacteristicProjection projection);


}
