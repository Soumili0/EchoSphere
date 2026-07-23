package com.ecosphere.mapper;

import com.ecosphere.dto.CarbonTransactionDto;
import com.ecosphere.entity.CarbonTransaction;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CarbonTransactionMapper {

    @Mapping(target = "departmentId",       source = "department.id")
    @Mapping(target = "departmentName",     source = "department.name")
    @Mapping(target = "emissionFactorId",   source = "emissionFactor.id")
    @Mapping(target = "emissionFactorName", source = "emissionFactor.name")
    @Mapping(target = "productId",          source = "product.id")
    @Mapping(target = "productName",        source = "product.name")
    CarbonTransactionDto toDto(CarbonTransaction entity);

    List<CarbonTransactionDto> toDtoList(List<CarbonTransaction> entities);

    @Mapping(target = "department",    ignore = true)
    @Mapping(target = "emissionFactor", ignore = true)
    @Mapping(target = "product",       ignore = true)
    CarbonTransaction toEntity(CarbonTransactionDto dto);
}
