package com.ecosphere.service;

import com.ecosphere.dto.DiversityMetricDto;
import com.ecosphere.entity.DiversityMetric;
import com.ecosphere.exception.ResourceNotFoundException;
import com.ecosphere.repository.DepartmentRepository;
import com.ecosphere.repository.DiversityMetricRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DiversityMetricService {

    private final DiversityMetricRepository repository;
    private final DepartmentRepository departmentRepository;

    @Transactional(readOnly = true)
    public List<DiversityMetricDto> findAll(Long deptId, Integer year) {
        return repository.findByDeptAndYear(deptId, year).stream()
                .map(this::toDto).collect(Collectors.toList());
    }

    @Transactional
    public DiversityMetricDto create(DiversityMetricDto dto) {
        DiversityMetric entity = new DiversityMetric();
        mapToEntity(dto, entity);
        return toDto(repository.save(entity));
    }

    @Transactional
    public DiversityMetricDto update(Long id, DiversityMetricDto dto) {
        DiversityMetric entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DiversityMetric", id));
        mapToEntity(dto, entity);
        return toDto(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        DiversityMetric e = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DiversityMetric", id));
        e.setDeleted(true);
        repository.save(e);
    }

    private void mapToEntity(DiversityMetricDto dto, DiversityMetric entity) {
        entity.setPeriodYear(dto.getPeriodYear());
        entity.setPeriodQuarter(dto.getPeriodQuarter());
        entity.setTotalEmployees(dto.getTotalEmployees() != null ? dto.getTotalEmployees() : 0);
        entity.setMaleCount(dto.getMaleCount() != null ? dto.getMaleCount() : 0);
        entity.setFemaleCount(dto.getFemaleCount() != null ? dto.getFemaleCount() : 0);
        entity.setOtherCount(dto.getOtherCount() != null ? dto.getOtherCount() : 0);
        entity.setMinorityCount(dto.getMinorityCount() != null ? dto.getMinorityCount() : 0);
        entity.setDisabilityCount(dto.getDisabilityCount() != null ? dto.getDisabilityCount() : 0);
        entity.setAvgTenureMonths(dto.getAvgTenureMonths());
        entity.setNotes(dto.getNotes());
        if (dto.getDepartmentId() != null)
            entity.setDepartment(departmentRepository.findById(dto.getDepartmentId()).orElse(null));
    }

    private DiversityMetricDto toDto(DiversityMetric e) {
        DiversityMetricDto dto = new DiversityMetricDto();
        dto.setId(e.getId());
        dto.setDepartmentId(e.getDepartment() != null ? e.getDepartment().getId() : null);
        dto.setDepartmentName(e.getDepartment() != null ? e.getDepartment().getName() : null);
        dto.setPeriodYear(e.getPeriodYear());
        dto.setPeriodQuarter(e.getPeriodQuarter());
        dto.setTotalEmployees(e.getTotalEmployees());
        dto.setMaleCount(e.getMaleCount());
        dto.setFemaleCount(e.getFemaleCount());
        dto.setOtherCount(e.getOtherCount());
        dto.setMinorityCount(e.getMinorityCount());
        dto.setDisabilityCount(e.getDisabilityCount());
        dto.setAvgTenureMonths(e.getAvgTenureMonths());
        dto.setNotes(e.getNotes());
        if (e.getTotalEmployees() != null && e.getTotalEmployees() > 0) {
            double nonMale = e.getFemaleCount() + e.getOtherCount();
            dto.setGenderDiversityPercent(nonMale / e.getTotalEmployees() * 100);
        }
        return dto;
    }
}
