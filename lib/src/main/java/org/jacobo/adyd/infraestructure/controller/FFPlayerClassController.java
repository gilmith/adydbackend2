package org.jacobo.adyd.infraestructure.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.jacobo.adyd.api.FfPlayerClassControllerApi;
import org.jacobo.adyd.api.dto.FfDto;
import org.jacobo.adyd.application.service.FfPlayerClassApplicationService;
import org.jacobo.adyd.infraestructure.mapper.FFMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class FFPlayerClassController implements FfPlayerClassControllerApi {

    private final FfPlayerClassApplicationService ffPlayerClassApplicationService;
    private final FFMapper ffMapper;
    @Override
    public ResponseEntity<FfDto> getPlayerClass(
            Long playerClassId,
            String xAPIVersion
    ){
        val playerClassModel = ffPlayerClassApplicationService.getPlayerClass(playerClassId);
        return
                ResponseEntity.ok(ffMapper.toDDFto(playerClassModel));
    }

}
