package org.jacobo.adyd.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.jacobo.adyd.domain.model.playerclass.FfPlayerClassModel;
import org.jacobo.adyd.domain.service.CharacteristicService;
import org.jacobo.adyd.domain.service.PlayerClassService;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class FfPlayerClassApplicationServiceImpl implements FfPlayerClassApplicationService{

    private final PlayerClassService playerClassService;
    private final CharacteristicService characteristicService;

    @Override
    public FfPlayerClassModel getPlayerClass(Long playerClassId) {
        val playerClassModel = playerClassService.getById(playerClassId);
        val characteristics = characteristicService.findByPlayerClassId(playerClassId);
        return FfPlayerClassModel.builder()
                .playerClassId(playerClassModel.getId())
                .description(playerClassModel.getDescription())
                .fileUrl(playerClassModel.getFileStoreUrl())
                .lastUpdate(Objects.nonNull(playerClassModel.getUpdateDate()) ? playerClassModel.getUpdateDate() : playerClassModel.getCreateDate())
                .lastUpdater(Objects.nonNull(playerClassModel.getUpdateUser()) ? playerClassModel.getUpdateUser() : playerClassModel.getCreateUser())
                .name(playerClassModel.getName())
                .characteristicModelList(characteristics)
                .build();
    }
}
