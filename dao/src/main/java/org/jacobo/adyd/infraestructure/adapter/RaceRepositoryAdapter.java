package org.jacobo.adyd.infraestructure.adapter;


import lombok.RequiredArgsConstructor;
import org.jacobo.adyd.domain.exception.NotFoundRunTimeException;
import org.jacobo.adyd.domain.model.RaceModel;
import org.jacobo.adyd.domain.repository.RaceRepository;
import org.jacobo.adyd.infraestructure.mapper.RaceMapper;
import org.jacobo.adyd.infraestructure.persistence.RaceJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RaceRepositoryAdapter implements RaceRepository {

    private final RaceJpaRepository raceJpaRepository;
    private final RaceMapper raceMapper;
    @Override
    public RaceModel save(RaceModel raceModel) {
        return raceMapper.toDomain(raceJpaRepository.save(raceMapper.toEntity(raceModel)));
    }

    @Override
    public RaceModel update(RaceModel raceModel) {
        return raceJpaRepository.findById(raceModel.getId())
                .map(current -> {
                    raceMapper.updateEntity(current, raceMapper.toEntity(raceModel));
                    return raceMapper.toDomain(raceJpaRepository.save(current));
                })
                .orElseThrow(() -> new NotFoundRunTimeException("Race id not found"));
    }

    @Override
    public Optional<RaceModel> findById(Long id) {
        return raceJpaRepository.findById(id).map(raceMapper::toDomain);
    }

    @Override
    public Page<RaceModel> findAll(PageRequest pagination) {
        return raceMapper.toDomain(raceJpaRepository.findAll(pagination));
    }

    @Override
    public void deleteById(Long id) {
        raceJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return raceJpaRepository.existsById(id);
    }

    @Override
    public long count() {
        return raceJpaRepository.count();
    }
}
