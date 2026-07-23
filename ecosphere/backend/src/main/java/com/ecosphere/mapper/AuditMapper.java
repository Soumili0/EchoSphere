package com.ecosphere.mapper;

import com.ecosphere.dto.AuditDto;
import com.ecosphere.entity.Audit;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AuditMapper {

    @Mapping(target = "departmentId",     source = "department.id")
    @Mapping(target = "departmentName",   source = "department.name")
    @Mapping(target = "leadAuditorId",    source = "leadAuditor.id")
    @Mapping(target = "leadAuditorName",  expression = "java(entity.getLeadAuditor() != null ? entity.getLeadAuditor().getFullName() : null)")
    @Mapping(target = "issueCount",       expression = "java(entity.getComplianceIssues() != null ? entity.getComplianceIssues().size() : 0)")
    AuditDto toDto(Audit entity);

    List<AuditDto> toDtoList(List<Audit> entities);

    @Mapping(target = "department",        ignore = true)
    @Mapping(target = "leadAuditor",       ignore = true)
    @Mapping(target = "complianceIssues",  ignore = true)
    Audit toEntity(AuditDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "department",        ignore = true)
    @Mapping(target = "leadAuditor",       ignore = true)
    @Mapping(target = "complianceIssues",  ignore = true)
    void updateEntity(AuditDto dto, @MappingTarget Audit entity);
}
