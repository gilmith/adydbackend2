package org.jacobo.adyd.infraestructure.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jacobo.adyd.api.PermissionControllerApi;
import org.jacobo.adyd.authentication.application.service.PermissionApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@Slf4j
@RequiredArgsConstructor
public class PermissionController implements PermissionControllerApi {

    private final PermissionApplicationService permissionApplicationService;


    @Override
    public ResponseEntity<List<String>> getPermissions(
            String xAPIVersion){
        return ResponseEntity.ok(permissionApplicationService.getPermission());
    }
}
