package org.jacobo.adyd.domain.model;

import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.core.io.Resource;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
@AllArgsConstructor
public class RaceModel extends BaseModel{

    private String name;
    private FileStoreModel fileStore;
    private String description;
    private Resource raceImage;


}
