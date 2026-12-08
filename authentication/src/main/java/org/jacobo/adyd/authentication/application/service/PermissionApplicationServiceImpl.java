package org.jacobo.adyd.authentication.application.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.jacobo.adyd.authentication.domain.model.PermissionModel;
import org.jacobo.adyd.authentication.domain.service.PermisionByRoleEnum;
import org.jacobo.adyd.authentication.domain.service.Permission;
import org.jacobo.adyd.authetication.infrastructure.security.AuthenticationUtils;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class PermissionApplicationServiceImpl implements PermissionApplicationService {

    private final Permission permission;

    @Override
    public List<String> getPermission() {
        val roles = AuthenticationUtils.getCurrentRole();
        return roles.stream()
                // Para cada rol del token JWT (ej: ROLE_admin), consulta las políticas de Casbin para ese rol + dominio "default"
                .map(rol -> permission.getPermissionByRole(rol, "default"))
                // Filtra los roles que no tienen permisos (mapas vacíos)
                .filter(permissionEffective -> !permissionEffective.isEmpty())
                // Para cada rol con permisos, combina los recursos (ej: /campaign) con los enums (CAMPAIGN_ADMIN) usando matches()
                .flatMap(permissionEffective ->
                        groupPermissionWithEnum(permissionEffective).stream()
                )
                // Elimina duplicados
                .distinct()
                .toList();
    }

    private List<String> groupPermissionWithEnum(
            Map<String, List<PermissionModel>> permissionEffective) {
        return Arrays.stream(PermisionByRoleEnum.values())
                // Para cada enum (ej: CAMPAIGN_ADMIN), filtra si coincide con algún recurso presente en los permisos del rol
                .filter(permissionEnum ->
                        permissionEffective.entrySet().stream()
                                // anyMatch: existe al menos un recurso (ej: "/campaign") que coincida con el pattern del enum (/campaign.*)
                                .anyMatch(entry ->
                                        permissionEnum.matches(entry.getKey())
                                                // Y ese recurso tenga al menos una acción que esté en las acciones del enum (ej: "view" en RACE_ADMIN)
                                                && entry.getValue().stream()
                                                .anyMatch(permission ->
                                                        permissionEnum.getActions()
                                                                .contains(permission.getAction())
                                                )
                                )
                        )
                // Mapea los enums filtrados a sus nombres (CAMPAIGN_ADMIN, RACE_ADMIN, PLAYER_CLASS_ADMIN)
                .map(Enum::name)
                .toList();
    }

}
