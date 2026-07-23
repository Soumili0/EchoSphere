package com.ecosphere.mapper;

import com.ecosphere.dto.EnvironmentalGoalDto;
import com.ecosphere.entity.EnvironmentalGoal;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EnvironmentalGoalMapper {

    @Mapping(target = "departmentId",   source = "department.id")
    @Mapping(target = "departmentName", source = "department.name")
    EnvironmentalGoalDto toDto(EnvironmentalGoal entity);

    List<EnvironmentalGoalDto> toDtoList(List<EnvironmentalGoal> entities);

    @Mapping(target = "department", ignore = true)
    EnvironmentalGoal toEntity(EnvironmentalGoalDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "department", ignore = true)
    void updateEntity(EnvironmentalGoalDto dto, @MappingTarget EnvironmentalGoal entity);
}
