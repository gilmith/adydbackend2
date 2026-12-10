package org.jacobo.adyd.domain.model.playerclass;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jacobo.adyd.domain.model.CharacteristicModel;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class FfPlayerClassModel {

    private Long playerClassId;
    private String name;
    private String hitDice;
    private String fileUrl;
    private String description;
    private String lastUpdater;
    private LocalDateTime lastUpdate;
    private List<CharacteristicModel> characteristicModelList;

}
