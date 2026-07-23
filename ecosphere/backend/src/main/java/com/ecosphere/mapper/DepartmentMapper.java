package com.ecosphere.mapper;

import com.ecosphere.dto.DepartmentDto;
import com.ecosphere.entity.Department;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DepartmentMapper {

    @Mapping(target = "parentId",   source = "parent.id")
    @Mapping(target = "parentName", source = "parent.name")
    DepartmentDto toDto(Department entity);

    List<DepartmentDto> toDtoList(List<Department> entities);

    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "children", ignore = true)
    @Mapping(target = "users",   ignore = true)
    Department toEntity(DepartmentDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "parent",   ignore = true)
    @Mapping(target = "children", ignore = true)
    @Mapping(target = "users",    ignore = true)
    void updateEntity(DepartmentDto dto, @MappingTarget Department entity);
}
