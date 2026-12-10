package org.jacobo.adyd.infraestructure.persistence;

import org.jacobo.adyd.infraestructure.entities.CharacteristicsEntity;
import org.jacobo.adyd.infraestructure.projection.FFCharacteristicProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface CharacteristicJpaRepository extends JpaRepository<CharacteristicsEntity, Long> {

    Optional<CharacteristicsEntity> findByCode(String code);

    @Query("""
        SELECT C FROM CharacteristicsEntity C JOIN C.raceCharacteristicsEntity RC
            JOIN RC.race R WHERE (C.code = :code OR C.name = :code) AND R.id = :raceId
    """)
    Optional<CharacteristicsEntity> findByCodeAndRace(String code, Long raceId);
    @Query("""
        SELECT C FROM CharacteristicsEntity C JOIN C.playerClassCharacteristicsEntity PCC
            JOIN PCC.playerClass PC WHERE (C.code = :code OR C.name = :code) AND PC.id = :playerClassId
    """)
   Optional<CharacteristicsEntity> findByCodeAndPlayerClass(String code, Long playerClassId);


    @Query("""
        SELECT pc.id as playerClassId,
               pcc.value as characteristicValue,
               pcc.symbol as symbol,
               pcc.characteristic.id as characteristicId,
               c.code as characteristicCode,
               c.name as characteristicName,
                c.type as characteristicType,
               c.builtIn as builtIn,
               c.description as characteristicDescription, 
               c.shortDescription as characteristicShortDescription
             FROM CharacteristicsEntity c 
            JOIN c.playerClassCharacteristicsEntity pcc
            JOIN pcc.playerClass pc 
            WHERE pc.id = :playerClassId
    """)
    List<FFCharacteristicProjection> findByPlayerClass(Long playerClassId);
}