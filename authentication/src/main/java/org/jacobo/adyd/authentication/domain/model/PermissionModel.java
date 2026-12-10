package org.jacobo.adyd.authentication.domain.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class PermissionModel {

    private String subject;
    private String domain;
    private String object;
    private String action;


}
