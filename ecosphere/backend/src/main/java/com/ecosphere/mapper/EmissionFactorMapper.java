package com.ecosphere.mapper;

import com.ecosphere.dto.EmissionFactorDto;
import com.ecosphere.entity.EmissionFactor;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmissionFactorMapper {

    EmissionFactorDto toDto(EmissionFactor entity);
    List<EmissionFactorDto> toDtoList(List<EmissionFactor> entities);
    EmissionFactor toEntity(EmissionFactorDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(EmissionFactorDto dto, @MappingTarget EmissionFactor entity);
}
