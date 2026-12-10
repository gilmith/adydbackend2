package org.jacobo.adyd.authentication.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.casbin.jcasbin.main.Enforcer;
import org.jacobo.adyd.authentication.application.mapper.PermissionMapper;
import org.jacobo.adyd.authentication.domain.model.PermissionModel;
import org.jacobo.adyd.authentication.domain.service.Permission;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
@Slf4j
public class PermissionImpl implements Permission {

    private final Enforcer enforcer;
    private final PermissionMapper permissionMapper;

    @Override
    public Map<String, List<PermissionModel>> getPermissionByRole(String role, String domain) {
        val enforceFilter = enforcer.getFilteredPolicy(0, role.replaceFirst("ROLE_", ""), domain);
        return permissionMapper.toModel(enforceFilter);
    }

}
