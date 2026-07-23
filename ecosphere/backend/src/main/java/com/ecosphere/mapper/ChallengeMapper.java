package com.ecosphere.mapper;

import com.ecosphere.dto.ChallengeDto;
import com.ecosphere.entity.Challenge;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ChallengeMapper {

    @Mapping(target = "categoryId",       source = "category.id")
    @Mapping(target = "categoryName",     source = "category.name")
    @Mapping(target = "departmentId",     source = "department.id")
    @Mapping(target = "departmentName",   source = "department.name")
    @Mapping(target = "createdByUserId",  source = "createdByUser.id")
    @Mapping(target = "createdByUserName", expression = "java(entity.getCreatedByUser() != null ? entity.getCreatedByUser().getFullName() : null)")
    @Mapping(target = "participantCount", expression = "java(entity.getParticipations() != null ? entity.getParticipations().size() : 0)")
    ChallengeDto toDto(Challenge entity);

    List<ChallengeDto> toDtoList(List<Challenge> entities);

    @Mapping(target = "category",       ignore = true)
    @Mapping(target = "department",     ignore = true)
    @Mapping(target = "createdByUser",  ignore = true)
    @Mapping(target = "participations", ignore = true)
    Challenge toEntity(ChallengeDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "category",       ignore = true)
    @Mapping(target = "department",     ignore = true)
    @Mapping(target = "createdByUser",  ignore = true)
    @Mapping(target = "participations", ignore = true)
    void updateEntity(ChallengeDto dto, @MappingTarget Challenge entity);
}
