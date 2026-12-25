package org.jacobo.adyd.infraestructure.mapper;


import org.jacobo.adyd.domain.model.RaceModel;
import org.jacobo.adyd.infraestructure.entities.RaceEntity;
import org.mapstruct.*;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring", uses = {CampaignMapper.class, FileStoreMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface RaceMapper {

    RaceModel toDomain(RaceEntity raceEntity);

    @Mappings(
            @Mapping(target = "fileStoreEntity", source = "fileStore")
    )
    RaceEntity toEntity(RaceModel raceModel);

    /**
     * Copia sobre la entidad gestionada solo las propiedades no nulas del source.
     * Las relaciones no modeladas en el dominio llegan como null y se ignoran,
     * de modo que no se desligan hijos ni se pisan campos existentes.
     */
    void updateEntity(@MappingTarget RaceEntity target, RaceEntity source);

    default Page<RaceModel> toDomain(Page<RaceEntity> raceEntities) {
        return raceEntities.map(this::toDomain);
    }
}
