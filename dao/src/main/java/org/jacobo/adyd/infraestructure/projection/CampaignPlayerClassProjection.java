package org.jacobo.adyd.infraestructure.projection;

import java.time.LocalDateTime;

public interface CampaignPlayerClassProjection {

    public String getCampaignName();
    public Long getCampaignId();
    public String getHitDice();
    public String getPlayerClassName();
    public Long getPlayerClassId();
    public LocalDateTime getCreateDate();
    public LocalDateTime getUpdateDate();
    public String createUser();
    public String updateUser();

}
