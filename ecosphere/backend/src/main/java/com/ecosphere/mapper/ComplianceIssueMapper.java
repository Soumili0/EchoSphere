package com.ecosphere.mapper;

import com.ecosphere.dto.ComplianceIssueDto;
import com.ecosphere.entity.ComplianceIssue;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ComplianceIssueMapper {

    @Mapping(target = "auditId",        source = "audit.id")
    @Mapping(target = "auditTitle",     source = "audit.title")
    @Mapping(target = "ownerId",        source = "owner.id")
    @Mapping(target = "ownerName",      expression = "java(entity.getOwner() != null ? entity.getOwner().getFullName() : null)")
    @Mapping(target = "departmentId",   source = "department.id")
    @Mapping(target = "departmentName", source = "department.name")
    ComplianceIssueDto toDto(ComplianceIssue entity);

    List<ComplianceIssueDto> toDtoList(List<ComplianceIssue> entities);

    @Mapping(target = "audit",      ignore = true)
    @Mapping(target = "owner",      ignore = true)
    @Mapping(target = "department", ignore = true)
    ComplianceIssue toEntity(ComplianceIssueDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "audit",      ignore = true)
    @Mapping(target = "owner",      ignore = true)
    @Mapping(target = "department", ignore = true)
    void updateEntity(ComplianceIssueDto dto, @MappingTarget ComplianceIssue entity);
}
