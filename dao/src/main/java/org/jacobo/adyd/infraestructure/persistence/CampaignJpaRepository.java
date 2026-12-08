package org.jacobo.adyd.infraestructure.persistence;

import org.jacobo.adyd.infraestructure.entities.CampaignEntity;
import org.jacobo.adyd.infraestructure.entities.RaceEntity;
import org.jacobo.adyd.infraestructure.projection.CampaignPlayerClassProjection;
import org.jacobo.adyd.infraestructure.projection.CampaignRaceProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Set;

public interface CampaignJpaRepository extends JpaRepository<CampaignEntity, Long> {

    @Query("""
        SELECT c.name as campaignName,
               c.id as campaignId,
               r.name as raceName,
               r.id as raceId,
               rc.createDate as createDate,
               rc.createUser as createUser,
               rc.updateDate as updateDate,
               rc.updateUser as updateUser
               FROM CampaignEntity c
               JOIN RaceCampaignEntity rc ON rc.id.campaignEntity.id = c.id
               JOIN RaceEntity r ON r.id = rc.id.raceEntity.id
               WHERE c.id = :campaignId
    """)
    List<CampaignRaceProjection> findAllRacesByCampaignId(Long campaignId);

    void deleteCampaignEntitiesByRaceEntities(Set<RaceEntity> raceEntities);

    @Query("""
               SELECT c.name as campaignName,
               c.id as campaignId,
               pc.name as playerClassName,
               pc.id as playerClassId,
               pcc.createDate as createDate,
               pcc.createUser as createUser,
               pcc.updateDate as updateDate,
               pcc.updateUser as updateUser
               FROM CampaignEntity c
               JOIN PlayerClassCampaignEntity pcc ON pcc.id.campaignEntity.id = c.id
               JOIN PlayerClassEntity pc ON pc.id = pcc.id.raceEntity.id
               WHERE c.id = :campaignId
    """)
    List<CampaignPlayerClassProjection> findAllPlayerClassForCampaign(Long campaignId);
}