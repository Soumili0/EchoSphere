package com.ecosphere.service;

import com.ecosphere.dto.EnvironmentalGoalDto;
import com.ecosphere.entity.EnvironmentalGoal;
import com.ecosphere.exception.ResourceNotFoundException;
import com.ecosphere.mapper.EnvironmentalGoalMapper;
import com.ecosphere.repository.DepartmentRepository;
import com.ecosphere.repository.EnvironmentalGoalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class EnvironmentalGoalService {

    private final EnvironmentalGoalRepository repository;
    private final EnvironmentalGoalMapper mapper;
    private final DepartmentRepository departmentRepository;

    @Transactional(readOnly = true)
    public Page<EnvironmentalGoalDto> search(Long deptId, EnvironmentalGoal.Status status, Pageable pageable) {
        return repository.search(deptId, status, pageable).map(this::enrichDto);
    }

    @Transactional(readOnly = true)
    public EnvironmentalGoalDto findById(Long id) {
        return enrichDto(getOrThrow(id));
    }

    @Transactional
    public EnvironmentalGoalDto create(EnvironmentalGoalDto dto) {
        EnvironmentalGoal entity = mapper.toEntity(dto);
        if (dto.getDepartmentId() != null)
            entity.setDepartment(departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department", dto.getDepartmentId())));
        return enrichDto(repository.save(entity));
    }

    @Transactional
    public EnvironmentalGoalDto update(Long id, EnvironmentalGoalDto dto) {
        EnvironmentalGoal entity = getOrThrow(id);
        mapper.updateEntity(dto, entity);
        if (dto.getDepartmentId() != null)
            entity.setDepartment(departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department", dto.getDepartmentId())));
        return enrichDto(repository.save(entity));
    }

    @Transactional
    public EnvironmentalGoalDto updateProgress(Long id, BigDecimal currentValue) {
        EnvironmentalGoal entity = getOrThrow(id);
        entity.setCurrentValue(currentValue);
        if (currentValue.compareTo(entity.getTargetValue()) >= 0)
            entity.setStatus(EnvironmentalGoal.Status.ACHIEVED);
        return enrichDto(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        EnvironmentalGoal e = getOrThrow(id);
        e.setDeleted(true);
        repository.save(e);
    }

    private EnvironmentalGoalDto enrichDto(EnvironmentalGoal entity) {
        EnvironmentalGoalDto dto = mapper.toDto(entity);
        if (entity.getTargetValue() != null && entity.getTargetValue().compareTo(BigDecimal.ZERO) > 0
                && entity.getCurrentValue() != null) {
            double pct = entity.getCurrentValue()
                    .divide(entity.getTargetValue(), 4, RoundingMode.HALF_UP).doubleValue() * 100;
            dto.setProgressPercent(Math.min(pct, 100.0));
        }
        return dto;
    }

    private EnvironmentalGoal getOrThrow(Long id) {
        return repository.findById(id)
                .filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("EnvironmentalGoal", id));
    }
}
