package org.jacobo.adyd.infraestructure.controller;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.jacobo.adyd.api.RaceControllerApi;
import org.jacobo.adyd.api.dto.PaginatedDto;
import org.jacobo.adyd.api.dto.RaceDto;
import org.jacobo.adyd.domain.model.RaceModel;
import org.jacobo.adyd.domain.service.RaceService;
import org.jacobo.adyd.infraestructure.mapper.PageMapper;
import org.jacobo.adyd.infraestructure.mapper.RaceDtoMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@Validated
public class RaceController implements RaceControllerApi {

    private final RaceService raceService;
    private final RaceDtoMapper raceDtoMapper;

    @Override
    public ResponseEntity<PaginatedDto> getAllRaces(
            String xAPIVersion,
            Integer page,
            Integer size,
            String sort
    ) {
        val pagination = PageMapper.of(page, size, sort);
        return ResponseEntity.ok(raceDtoMapper.toDto(raceService.getAllRaces(pagination), xAPIVersion));
    }

    @Override
    public ResponseEntity<RaceDto> createNewRace(String xAPIVersion, RaceDto raceDto) {
        return ResponseEntity.ok(raceDtoMapper.toDto(raceService.createNewRace(raceDtoMapper.toModel(raceDto)), xAPIVersion));
    }

    @Override
    public ResponseEntity<Void> deleteRace(Long raceId, String xAPIVersion) {
        raceService.deleteRace(raceId);
        return ResponseEntity.accepted().build();
    }

    @Override
    public ResponseEntity<RaceDto> getRaceById(Long raceId, String xAPIVersion) {
        return ResponseEntity.ok(raceDtoMapper.toDto(raceService.getRaceById(raceId), xAPIVersion));
    }

    @Override
    public ResponseEntity<RaceDto> modifyRace(Long raceId,
                                              String xAPIVersion,
                                              String name,
                                              String description,
                                              MultipartFile raceImage) {
        try {
            return ResponseEntity.ok(raceDtoMapper
                    .toDto(raceService.updateRace(raceId,
                                    RaceModel.builder()
                                            .id(raceId)
                                            .name(name)
                                            .description(description)
                                            .raceImage(Objects.nonNull(raceImage) ? raceImage.getResource() : null)
                                            .build()),
                            xAPIVersion));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
