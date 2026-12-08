package org.jacobo.adyd.infraestructure.entities;


import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Table(name = "campaign_player_class")
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class PlayerClassCampaignEntity extends CommonRelationEntity{

    @EmbeddedId
    private PlayerClassCampaignId id;


}
