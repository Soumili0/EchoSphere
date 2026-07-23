package com.ecosphere.mapper;

import com.ecosphere.dto.CsrActivityDto;
import com.ecosphere.entity.CsrActivity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CsrActivityMapper {

    @Mapping(target = "categoryId",     source = "category.id")
    @Mapping(target = "categoryName",   source = "category.name")
    @Mapping(target = "organizerId",    source = "organizer.id")
    @Mapping(target = "organizerName",  expression = "java(entity.getOrganizer() != null ? entity.getOrganizer().getFullName() : null)")
    @Mapping(target = "departmentId",   source = "department.id")
    @Mapping(target = "departmentName", source = "department.name")
    @Mapping(target = "participantCount", expression = "java(entity.getParticipations() != null ? entity.getParticipations().size() : 0)")
    CsrActivityDto toDto(CsrActivity entity);

    List<CsrActivityDto> toDtoList(List<CsrActivity> entities);

    @Mapping(target = "category",       ignore = true)
    @Mapping(target = "organizer",      ignore = true)
    @Mapping(target = "department",     ignore = true)
    @Mapping(target = "participations", ignore = true)
    CsrActivity toEntity(CsrActivityDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "category",       ignore = true)
    @Mapping(target = "organizer",      ignore = true)
    @Mapping(target = "department",     ignore = true)
    @Mapping(target = "participations", ignore = true)
    void updateEntity(CsrActivityDto dto, @MappingTarget CsrActivity entity);
}
