package org.jacobo.adyd.authentication.domain.service;

import org.jacobo.adyd.authentication.domain.model.PermissionModel;

import java.util.List;
import java.util.Map;

public interface Permission {

    Map<String, List<PermissionModel>> getPermissionByRole(String role, String domain);

}
