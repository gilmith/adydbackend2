package org.jacobo.adyd.infraestructure.mapper;

import org.jacobo.adyd.api.dto.PaginatedDto;
import org.jacobo.adyd.api.dto.PaginatedDtoContentInner;
import org.jacobo.adyd.api.dto.RaceDto;
import org.jacobo.adyd.domain.model.RaceModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface RaceDtoMapper {

    @Mapping(target = "lastUpdate", expression = "java(resolveLastUpdate(race, xApiVersion))")
    @Mapping(target = "lastUpdater", expression = "java(resolveLastUpdater(race, xApiVersion))")
    @Mapping(target = "fileStoreUrl", source = "race.fileStore.url")
    RaceDto toDto(RaceModel race, String xApiVersion);

    default LocalDateTime resolveLastUpdate(RaceModel raceModel, String xApiVersion) {
        if(xApiVersion.equals("2.0")) {
            if (Objects.nonNull(raceModel.getUpdateDate()) && raceModel.getUpdateDate().isAfter(raceModel.getCreateDate())) {
                return raceModel.getUpdateDate();
            }
            return raceModel.getCreateDate();
        }
        return null;
    }

    default String resolveLastUpdater(RaceModel raceModel, String xApiVersion) {
        if(xApiVersion.equals("2.0")) {
            if (Objects.nonNull(raceModel.getUpdateDate()) && raceModel.getUpdateDate().isAfter(raceModel.getCreateDate())) {
                return raceModel.getUpdateUser();
            }
            return raceModel.getCreateUser();
        }
        return null;
    }


    RaceModel toModel(RaceDto raceDto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    RaceModel getModifiedRace(@MappingTarget RaceModel target, RaceModel source);

    @Mapping(target = "page", source = "raceModels.number")
    @Mapping(target = "totalPages", source = "raceModels.totalPages")
    @Mapping(target = "totalElements", source = "raceModels.totalElements")
    @Mapping(target = "content", expression = "java(mapContent(raceModels.getContent(), xApiVersion))")
    PaginatedDto toDto(Page<RaceModel> raceModels, String xApiVersion);


    default List<PaginatedDtoContentInner> mapContent(
            List<RaceModel> content, String xApiVersion) {
        if (content == null) {
            return null;
        }
        return content.stream()
                .map(item -> (PaginatedDtoContentInner) toDto(item, xApiVersion))
                .toList();
    }

}