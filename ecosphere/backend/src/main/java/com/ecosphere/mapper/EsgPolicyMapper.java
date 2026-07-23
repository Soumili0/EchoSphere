package com.ecosphere.mapper;

import com.ecosphere.dto.EsgPolicyDto;
import com.ecosphere.entity.EsgPolicy;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EsgPolicyMapper {

    @Mapping(target = "ownerId",   source = "owner.id")
    @Mapping(target = "ownerName", expression = "java(entity.getOwner() != null ? entity.getOwner().getFullName() : null)")
    EsgPolicyDto toDto(EsgPolicy entity);

    List<EsgPolicyDto> toDtoList(List<EsgPolicy> entities);

    @Mapping(target = "owner",           ignore = true)
    @Mapping(target = "acknowledgements", ignore = true)
    EsgPolicy toEntity(EsgPolicyDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "owner",           ignore = true)
    @Mapping(target = "acknowledgements", ignore = true)
    void updateEntity(EsgPolicyDto dto, @MappingTarget EsgPolicy entity);
}
