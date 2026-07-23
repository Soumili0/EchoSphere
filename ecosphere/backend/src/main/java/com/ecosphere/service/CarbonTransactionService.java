package com.ecosphere.service;

import com.ecosphere.dto.CarbonTransactionDto;
import com.ecosphere.entity.*;
import com.ecosphere.exception.ResourceNotFoundException;
import com.ecosphere.mapper.CarbonTransactionMapper;
import com.ecosphere.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CarbonTransactionService {

    private final CarbonTransactionRepository repository;
    private final CarbonTransactionMapper mapper;
    private final DepartmentRepository departmentRepository;
    private final EmissionFactorRepository emissionFactorRepository;
    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public Page<CarbonTransactionDto> search(Long deptId, LocalDate from, LocalDate to,
                                              CarbonTransaction.SourceType sourceType, Pageable pageable) {
        return repository.search(deptId, from, to, sourceType, pageable).map(mapper::toDto);
    }

    @Transactional(readOnly = true)
    public CarbonTransactionDto findById(Long id) {
        return mapper.toDto(getOrThrow(id));
    }

    @Transactional
    public CarbonTransactionDto create(CarbonTransactionDto dto) {
        CarbonTransaction entity = mapper.toEntity(dto);
        entity.setReferenceNo("CT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        resolveRelations(entity, dto);
        if (entity.getEmissionFactor() != null && entity.getQuantity() != null) {
            entity.setEmissionValue(entity.getQuantity().multiply(entity.getEmissionFactor().getFactorValue()));
        }
        return mapper.toDto(repository.save(entity));
    }

    @Transactional
    public CarbonTransactionDto update(Long id, CarbonTransactionDto dto) {
        CarbonTransaction entity = getOrThrow(id);
        resolveRelations(entity, dto);
        entity.setQuantity(dto.getQuantity());
        entity.setUnit(dto.getUnit());
        entity.setTransactionDate(dto.getTransactionDate());
        entity.setNotes(dto.getNotes());
        entity.setSourceType(dto.getSourceType());
        entity.setSourceRefId(dto.getSourceRefId());
        if (entity.getEmissionFactor() != null && entity.getQuantity() != null) {
            entity.setEmissionValue(entity.getQuantity().multiply(entity.getEmissionFactor().getFactorValue()));
        }
        return mapper.toDto(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        CarbonTransaction e = getOrThrow(id);
        e.setDeleted(true);
        repository.save(e);
    }

    @Transactional(readOnly = true)
    public BigDecimal getDeptEmissions(Long deptId, LocalDate from, LocalDate to) {
        BigDecimal r = repository.sumEmissionsByDeptAndDateRange(deptId, from, to);
        return r != null ? r : BigDecimal.ZERO;
    }

    private void resolveRelations(CarbonTransaction entity, CarbonTransactionDto dto) {
        if (dto.getDepartmentId() != null)
            entity.setDepartment(departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department", dto.getDepartmentId())));
        if (dto.getEmissionFactorId() != null)
            entity.setEmissionFactor(emissionFactorRepository.findById(dto.getEmissionFactorId())
                    .orElseThrow(() -> new ResourceNotFoundException("EmissionFactor", dto.getEmissionFactorId())));
        if (dto.getProductId() != null)
            entity.setProduct(productRepository.findById(dto.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product", dto.getProductId())));
    }

    private CarbonTransaction getOrThrow(Long id) {
        return repository.findById(id)
                .filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("CarbonTransaction", id));
    }
}
