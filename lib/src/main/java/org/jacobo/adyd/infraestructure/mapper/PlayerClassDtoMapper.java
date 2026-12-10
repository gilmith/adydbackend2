package org.jacobo.adyd.infraestructure.mapper;


import org.jacobo.adyd.api.dto.CreatePlayerClassDto;
import org.jacobo.adyd.api.dto.PaginatedDto;
import org.jacobo.adyd.api.dto.PaginatedDtoContentInner;
import org.jacobo.adyd.api.dto.PlayerClassDto;
import org.jacobo.adyd.domain.model.PlayerClassModel;
import org.jacobo.adyd.domain.model.RaceModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Mapper(componentModel = "spring")
public interface PlayerClassDtoMapper {

    PlayerClassModel toModel(PlayerClassDto playerClassDto);

    @Mapping(target = "fileStoreUrl", source = "fileStoreUl")
    PlayerClassModel toModel(CreatePlayerClassDto createPlayerClassDto);

    @Mapping(target = "lastUpdate", expression = "java(resolveLastUpdate(playerClassModel, xApiVersion))")
    @Mapping(target = "lastUpdater", expression = "java(resolveLastUpdater(playerClassModel, xApiVersion))")
    PlayerClassDto toDto(PlayerClassModel playerClassModel, String xApiVersion);


    default LocalDateTime resolveLastUpdate(PlayerClassModel playerClassModel, String xApiVersion) {
        if(xApiVersion.equals("2.0")) {
            if (Objects.nonNull(playerClassModel.getUpdateDate()) && playerClassModel.getUpdateDate().isAfter(playerClassModel.getCreateDate())) {
                return playerClassModel.getUpdateDate();
            }
            return playerClassModel.getCreateDate();
        }
        return null;
    }

    default String resolveLastUpdater(PlayerClassModel playerClassModel, String xApiVersion) {
        if(xApiVersion.equals("2.0")) {
            if (Objects.nonNull(playerClassModel.getUpdateDate()) && playerClassModel.getUpdateDate().isAfter(playerClassModel.getCreateDate())) {
                return playerClassModel.getUpdateUser();
            }
            return playerClassModel.getCreateUser();
        }
        return null;
    }



    @Mapping(target = "page", source = "playerClassModels.number")
    @Mapping(target = "totalPages", source = "playerClassModels.totalPages")
    @Mapping(target = "totalElements", source = "playerClassModels.totalElements")
    @Mapping(target = "content", expression = "java(mapContent(playerClassModels.getContent(), xApiVersion))")
    PaginatedDto toDto(Page<PlayerClassModel> playerClassModels, String xApiVersion);

    default List<PaginatedDtoContentInner> mapContent(
            List<PlayerClassModel> content, String xApiVersion) {
        if (content == null) {
            return null;
        }
        return content.stream()
                .map(item -> (PaginatedDtoContentInner) toDto(item, xApiVersion))
                .toList();
    }
}
