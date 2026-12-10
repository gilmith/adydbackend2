package org.jacobo.adyd.infraestructure.adapter;


import lombok.RequiredArgsConstructor;
import org.jacobo.adyd.domain.model.CharacteristicModel;
import org.jacobo.adyd.domain.model.PlayerClassModel;
import org.jacobo.adyd.domain.model.RaceModel;
import org.jacobo.adyd.domain.repository.CharacteristicRepository;
import org.jacobo.adyd.infraestructure.mapper.CharacteristicMapper;
import org.jacobo.adyd.infraestructure.persistence.CharacteristicJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CharacteristicRepositoryAdapter implements CharacteristicRepository {

    private final CharacteristicJpaRepository characteristicJpaRepository;
    private final CharacteristicMapper characteristicMapper;

    @Override
    public CharacteristicModel save(CharacteristicModel characteristicModel) {
        return characteristicMapper.toCharacteristic(
                characteristicJpaRepository.save(characteristicMapper.toEntity(characteristicModel)));
    }

    @Override
    public Optional<CharacteristicModel> findByCode(String code) {
        return characteristicJpaRepository.findByCode(code).map(characteristicMapper::toCharacteristic);
    }

    @Override
    public Optional<CharacteristicModel> findById(Long id) {
        return characteristicJpaRepository.findById(id).map(characteristicMapper::toCharacteristic);
    }

    @Override
    public Optional<CharacteristicModel> findByCodeAndRace(String code, Long raceId) {
        return characteristicJpaRepository.findByCodeAndRace(code, raceId).map(characteristicMapper::toCharacteristic);
    }

    @Override
    public CharacteristicModel saveNewCharacteristic(CharacteristicModel characteristicModel, RaceModel raceModel) {
        return characteristicMapper.toCharacteristic(characteristicJpaRepository.save(characteristicMapper.toEntity(characteristicModel)));
    }

    @Override
    public Optional<CharacteristicModel> findByCodeAndPlayerClass(String code, Long playerClassId) {
        return characteristicJpaRepository.findByCodeAndPlayerClass(code, playerClassId).map(characteristicMapper::toCharacteristic);
    }

    @Override
    public CharacteristicModel saveNewCharacteristic(CharacteristicModel characteristicModel, PlayerClassModel playerClassModel) {
        return characteristicMapper.toCharacteristic(characteristicJpaRepository.save(characteristicMapper.toEntity(characteristicModel)));
    }

    @Override
    public List<CharacteristicModel> findByPlayerClass(Long playerClassId) {
        return characteristicJpaRepository.findByPlayerClass(playerClassId).stream().map(characteristicMapper::toCharacteristic).toList();
    }
}