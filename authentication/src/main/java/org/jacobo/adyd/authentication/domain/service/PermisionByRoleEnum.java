
package org.jacobo.adyd.authentication.domain.service;

import java.util.List;
import java.util.regex.Pattern;

public enum PermisionByRoleEnum {

    CAMPAIGN_ADMIN("^/campaign(/.*)?$", List.of("create", "view", "edit", "delete")),
    RACE_ADMIN("^/race(/.*)?$", List.of("create", "view", "edit", "delete")),
    PLAYER_CLASS_ADMIN("^/player-class(/.*)?$", List.of("create", "view", "edit", "delete"));

    private final String resource;
    private final List<String> actions;

    PermisionByRoleEnum(String resource, List<String> actions) {
        this.resource = resource;
        this.actions = actions;
    }

    public String getResource() {
        return resource;
    }

    public List<String> getActions() {
        return actions;
    }

    public boolean matches(String resource) {
        return Pattern.matches(this.resource, resource);
    }
}
