package org.jacobo.adyd.infraestructure.projection;

import java.time.LocalDateTime;

public interface CampaignRaceProjection {

    String getCampaignName();
    Long getCampaignId();
    String getRaceName();
    Long getRaceId();
    LocalDateTime getCreateDate();
    String getCreateUser();
    LocalDateTime getUpdateDate();
    String getUpdateUser();
}
