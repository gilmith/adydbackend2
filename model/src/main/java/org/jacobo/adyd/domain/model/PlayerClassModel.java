package org.jacobo.adyd.domain.model;


import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@Data
@NoArgsConstructor
@SuperBuilder
public class PlayerClassModel extends BaseModel{

    private String name;
    private String hitDice;
    private String fileStoreUrl;
    private String description;
}
