package org.jacobo.adyd.infraestructure.mapper;

import org.jacobo.adyd.api.dto.FfDto;
import org.jacobo.adyd.domain.model.playerclass.FfPlayerClassModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring", uses = {CharacteristicDtoMapper.class})
public interface FFMapper {


    @Mappings(value = {
            @Mapping(target = "id", source = "playerClassId"),
            @Mapping(target = "fileStoreUrl", source = "fileUrl"),
            @Mapping(target = "characteristics", source = "characteristicModelList")
    })
    FfDto toDDFto(FfPlayerClassModel model);

}
