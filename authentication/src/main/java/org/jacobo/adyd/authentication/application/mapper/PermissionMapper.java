package org.jacobo.adyd.authentication.application.mapper;


import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.jacobo.adyd.authentication.domain.model.PermissionModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Slf4j
public class PermissionMapper {

    public Map<String, List<PermissionModel>> toModel(List<List<String>> enforcePermission) {
        val listPermission = enforcePermission.stream().map(this::toPermission).toList();
        log.trace(listPermission.toString());
        return listPermission.stream()
                .collect(Collectors.groupingBy(PermissionModel::getObject));
    }

    private PermissionModel toPermission(List<String> enforcePermissionInner){
            val permission = new PermissionModel();
            permission.setSubject(enforcePermissionInner.getFirst());
            permission.setDomain(enforcePermissionInner.get(1));
            permission.setObject(enforcePermissionInner.get(2));
            permission.setAction(enforcePermissionInner.getLast());
            return permission;
    }

}
