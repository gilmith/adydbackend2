package org.jacobo.adyd.infraestructure.mapper;

import org.jacobo.adyd.api.dto.*;
import org.jacobo.adyd.domain.model.*;
import org.mapstruct.*;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Mapper(componentModel = "spring", uses = {RaceDtoMapper.class, PlayerClassDtoMapper.class}, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CampaignDtoMapper {

    @Mapping(target = "fileStoreUrl", source = "campaign.fileStore.url")
    @Mapping(target = "description", source = "campaign.campaignDescription")
    @Mapping(target = "lastUpdate", expression = "java(resolveLastUpdate(campaign, xApiVersion))")
    @Mapping(target = "lastUpdater", expression = "java(resolveLastUpdater(campaign, xApiVersion))")
    CampaignDto toDto(CampaignModel campaign, String xApiVersion);

    default LocalDateTime resolveLastUpdate(CampaignModel campaignModel, String xApiVersion) {
        if(xApiVersion.equals("2.0")) {
            if (Objects.nonNull(campaignModel.getUpdateDate()) && campaignModel.getUpdateDate().isAfter(campaignModel.getCreateDate())) {
                return campaignModel.getUpdateDate();
            }
            return campaignModel.getCreateDate();
        }
        return null;
    }

    default String resolveLastUpdater(CampaignModel campaignModel, String xApiVersion) {
        if(xApiVersion.equals("2.0")) {
            if (Objects.nonNull(campaignModel.getUpdateDate()) && campaignModel.getUpdateDate().isAfter(campaignModel.getCreateDate())) {
                return campaignModel.getUpdateUser();
            }
            return campaignModel.getCreateUser();
        }
        return null;
    }


    @Mapping(target = "page", source = "campaign.number")
    @Mapping(target = "totalPages", source = "campaign.totalPages")
    @Mapping(target = "totalElements", source = "campaign.totalElements")
    @Mapping(target = "content", expression = "java(mapContent(campaign.getContent(), xApiVersion))")
    PaginatedDto toDto(Page<CampaignModel> campaign, String xApiVersion);

    default List<PaginatedDtoContentInner> mapContent(
            List<CampaignModel> content, String xApiVersion) {
        if (content == null) {
            return null;
        }
        return content.stream()
                .map(item -> (PaginatedDtoContentInner) toDto(item, xApiVersion))
                .toList();
    }

    @Mapping(target = "campaignDescription", source = "description")
    CampaignModel toModel(CampaignDto campaign);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "createUser", ignore = true)
    @Mapping(target = "updateDate", ignore = true)
    @Mapping(target = "updateUser", ignore = true)
    @Mapping(target = "races", ignore = true)
    @Mapping(target = "playerClasses", ignore = true)
    @Mapping(target = "name", conditionExpression = "java(source.getName() == null)", ignore = true)
    CampaignModel getModifiedCampaignModel(@MappingTarget CampaignModel target, CampaignModel source);

    @Mapping(target = "campaign", source = "campaignRace.campaignName")
    @Mapping(target = "races", expression = "java(mapRaces(campaignRace.getRaces(), xApiVersion))")
    CampaignRaceDto toCampaignRaceDto(CampaignRaceModel campaignRace, String xApiVersion);

    default List<RaceDto> mapRaces(List<RaceModel> races, String xApiVersion) {
        if (races == null) {
            return null;
        }
        return races.stream()
                .map(race -> toRaceDto(race, xApiVersion))
                .toList();
    }

    @Mapping(target = "lastUpdate", expression = "java(resolveLastUpdate(race, xApiVersion))")
    @Mapping(target = "lastUpdater", expression = "java(resolveLastUpdater(race, xApiVersion))")
    RaceDto toRaceDto(RaceModel race, String xApiVersion);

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

    @Mapping(target = "lastUpdate", expression = "java(resolveLastUpdate(playerClassModel, xApiVersion))")
    @Mapping(target = "lastUpdater", expression = "java(resolveLastUpdater(playerClassModel, xApiVersion))")
    PlayerClassDto toPlayerClassDto(PlayerClassModel playerClassModel, String xApiVersion);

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

    @Mapping(target = "campaign", source = "playerClassForCampaign.campaign")
    @Mapping(target = "playerClass", expression = "java(mapPlayerClass(playerClassForCampaign.getPlayerClass(), xAPIVersion))")
    CampaignPlayerClassDto toCampaignPlayerClassDto(CampaignPlayerClassModel playerClassForCampaign, String xAPIVersion);

    default List<PlayerClassDto> mapPlayerClass(List<PlayerClassModel> playerClassModels, String xApiVersion) {
        if (playerClassModels == null) {
            return null;
        }
        return playerClassModels.stream()
                .map(playerClass -> toPlayerClassDto(playerClass, xApiVersion))
                .toList();
    }
    @Mappings(value ={
          @Mapping(target = "name", source = "name"),
          @Mapping(target = "campaignDescription", source = "description"),
          @Mapping(target = "campaignImage", qualifiedByName = "getOrNullImage")
    })
    CampaignModel toModelFromParams(String name, String description, MultipartFile campaignImage);

    @Named("getOrNullImage")
    default Resource getOrNullImage(MultipartFile image){
        if(image.getResource() == null) {
            return null;
        }
        return image.getResource();
    }
}
