package com.ecosphere.service;

import com.ecosphere.dto.EmissionFactorDto;
import com.ecosphere.entity.EmissionFactor;
import com.ecosphere.exception.ResourceNotFoundException;
import com.ecosphere.mapper.EmissionFactorMapper;
import com.ecosphere.repository.EmissionFactorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmissionFactorService {

    private final EmissionFactorRepository repository;
    private final EmissionFactorMapper mapper;

    @Transactional(readOnly = true)
    public Page<EmissionFactorDto> search(EmissionFactor.SourceType sourceType,
                                          EmissionFactor.Status status,
                                          String keyword, Pageable pageable) {
        return repository.search(sourceType, status, keyword, pageable).map(mapper::toDto);
    }

    @Transactional(readOnly = true)
    public EmissionFactorDto findById(Long id) {
        return mapper.toDto(getOrThrow(id));
    }

    @Transactional
    public EmissionFactorDto create(EmissionFactorDto dto) {
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    @Transactional
    public EmissionFactorDto update(Long id, EmissionFactorDto dto) {
        EmissionFactor entity = getOrThrow(id);
        mapper.updateEntity(dto, entity);
        return mapper.toDto(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        EmissionFactor e = getOrThrow(id);
        e.setDeleted(true);
        repository.save(e);
    }

    private EmissionFactor getOrThrow(Long id) {
        return repository.findById(id)
                .filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("EmissionFactor", id));
    }
}
