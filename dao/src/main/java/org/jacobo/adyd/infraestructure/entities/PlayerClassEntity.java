package org.jacobo.adyd.infraestructure.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Set;

@EqualsAndHashCode(callSuper = true, exclude = {"campaigns", "playerClassCharacteristicEntities"})
@ToString(callSuper = true, exclude = {"campaigns",  "playerClassCharacteristicEntities"})
@Entity
@Table(name = "player_class")
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class PlayerClassEntity extends CommonEntity {

    @Column(name = "name")
    private String name;

    @Column(name = "hit_dice")
    private String hitDice;

    @ManyToMany(mappedBy = "playerClasses", fetch = FetchType.LAZY)
    private Set<CampaignEntity> campaigns;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_player_class")
    private Set<PlayerClassCharacteristicEntity> playerClassCharacteristicEntities;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "file_store_id")
    private FileStoreEntity fileStoreEntity;
}
