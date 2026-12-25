package org.jacobo.adyd.application.service;

import lombok.RequiredArgsConstructor;
import lombok.val;
import org.jacobo.adyd.domain.exception.NotFoundRunTimeException;
import org.jacobo.adyd.domain.model.RaceModel;
import org.jacobo.adyd.domain.model.filestore.BucketEnum;
import org.jacobo.adyd.domain.repository.RaceRepository;
import org.jacobo.adyd.domain.service.FileService;
import org.jacobo.adyd.domain.service.RaceService;
import org.jacobo.adyd.infraestructure.mapper.RaceDtoMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.io.IOException;

@RequiredArgsConstructor
@Service
@Validated
public class RaceServiceImpl implements RaceService {

    private final RaceRepository raceRepository;
    private final RaceDtoMapper raceDtoMapper;
    private final FileService fileService;

    @Override
    public Page<RaceModel> getAllRaces(PageRequest pagination) {
        return raceRepository.findAll(pagination);
    }

    @Override
    public RaceModel createNewRace(RaceModel raceModel) {
        return raceRepository.save(raceModel);
    }

    @Override
    public void deleteRace(Long id) {
        raceRepository.deleteById(id);
    }

    @Override
    public RaceModel getRaceById(Long raceId) {
        return raceRepository.findById(raceId).orElseThrow(() -> new NotFoundRunTimeException("Race id not found"));
    }

    @Override
    public RaceModel updateRace(Long raceId, RaceModel raceModel) throws IOException {
        if (raceModel.getRaceImage() != null && raceModel.getRaceImage().exists()) {
            val resource = raceModel.getRaceImage();
            val fileName = resource.getFilename() != null ? resource.getFilename() : "race_image";
            raceModel.setFileStore(fileService.uploadAndGenerateUrl(fileName, BucketEnum.RACES, raceModel.getRaceImage().getInputStream()));
        }
        return raceRepository.update(raceModel);
    }
}
