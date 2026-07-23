package com.ecosphere.mapper;

import com.ecosphere.dto.BadgeDto;
import com.ecosphere.dto.EmployeeBadgeDto;
import com.ecosphere.entity.Badge;
import com.ecosphere.entity.EmployeeBadge;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BadgeMapper {

    BadgeDto toDto(Badge entity);
    List<BadgeDto> toDtoList(List<Badge> entities);

    @Mapping(target = "employeeBadges", ignore = true)
    Badge toEntity(BadgeDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "employeeBadges", ignore = true)
    void updateEntity(BadgeDto dto, @MappingTarget Badge entity);

    @Mapping(target = "employeeId",   source = "employee.id")
    @Mapping(target = "employeeName", expression = "java(entity.getEmployee() != null ? entity.getEmployee().getFullName() : null)")
    @Mapping(target = "badgeId",      source = "badge.id")
    @Mapping(target = "badgeName",    source = "badge.name")
    @Mapping(target = "badgeIconUrl", source = "badge.iconUrl")
    @Mapping(target = "badgeCategory",source = "badge.category")
    EmployeeBadgeDto toEmployeeBadgeDto(EmployeeBadge entity);

    List<EmployeeBadgeDto> toEmployeeBadgeDtoList(List<EmployeeBadge> entities);
}
