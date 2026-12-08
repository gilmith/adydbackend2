package org.jacobo.adyd.infraestructure.entities;

import jakarta.persistence.Embeddable;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlayerClassCampaignId {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "campaign_id")
    private CampaignEntity campaignEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_class_id")
    private PlayerClassEntity raceEntity;


}
