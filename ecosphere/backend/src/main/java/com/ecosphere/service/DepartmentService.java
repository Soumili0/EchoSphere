package com.ecosphere.service;

import com.ecosphere.dto.DepartmentDto;
import com.ecosphere.entity.Department;
import com.ecosphere.exception.BadRequestException;
import com.ecosphere.exception.ConflictException;
import com.ecosphere.exception.ResourceNotFoundException;
import com.ecosphere.mapper.DepartmentMapper;
import com.ecosphere.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Transactional(readOnly = true)
    public Page<DepartmentDto> search(String name, Pageable pageable) {
        return departmentRepository.searchByName(name, pageable).map(departmentMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<DepartmentDto> findAll() {
        return departmentMapper.toDtoList(departmentRepository.findAllActive());
    }

    @Transactional(readOnly = true)
    public DepartmentDto findById(Long id) {
        return departmentMapper.toDto(getOrThrow(id));
    }

    @Transactional
    public DepartmentDto create(DepartmentDto dto) {
        if (departmentRepository.existsByCodeAndDeletedFalse(dto.getCode()))
            throw new ConflictException("Department code already exists: " + dto.getCode());
        Department entity = departmentMapper.toEntity(dto);
        if (dto.getParentId() != null) entity.setParent(getOrThrow(dto.getParentId()));
        return departmentMapper.toDto(departmentRepository.save(entity));
    }

    @Transactional
    public DepartmentDto update(Long id, DepartmentDto dto) {
        Department entity = getOrThrow(id);
        if (!entity.getCode().equals(dto.getCode())
                && departmentRepository.existsByCodeAndDeletedFalse(dto.getCode()))
            throw new ConflictException("Department code already exists: " + dto.getCode());
        departmentMapper.updateEntity(dto, entity);
        if (dto.getParentId() != null) {
            if (dto.getParentId().equals(id)) throw new BadRequestException("Cannot be its own parent");
            entity.setParent(getOrThrow(dto.getParentId()));
        } else {
            entity.setParent(null);
        }
        return departmentMapper.toDto(departmentRepository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        Department entity = getOrThrow(id);
        entity.setDeleted(true);
        entity.setStatus(Department.Status.INACTIVE);
        departmentRepository.save(entity);
    }

    private Department getOrThrow(Long id) {
        return departmentRepository.findById(id)
                .filter(d -> !Boolean.TRUE.equals(d.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("Department", id));
    }
}
