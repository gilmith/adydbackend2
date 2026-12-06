package org.jacobo.adyd.infraestructure.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Table(name = "race_campaign")
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class RaceCampaignEntity extends CommonRelationEntity {

    @EmbeddedId
    private RaceCampaignId id;


}
