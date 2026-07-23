package com.ecosphere.mapper;

import com.ecosphere.dto.EmployeeParticipationDto;
import com.ecosphere.entity.EmployeeParticipation;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmployeeParticipationMapper {

    @Mapping(target = "employeeId",     source = "employee.id")
    @Mapping(target = "employeeName",   expression = "java(entity.getEmployee() != null ? entity.getEmployee().getFullName() : null)")
    @Mapping(target = "employeeAvatar", source = "employee.avatarUrl")
    @Mapping(target = "activityId",     source = "activity.id")
    @Mapping(target = "activityTitle",  source = "activity.title")
    @Mapping(target = "approvedById",   source = "approvedBy.id")
    @Mapping(target = "approvedByName", expression = "java(entity.getApprovedBy() != null ? entity.getApprovedBy().getFullName() : null)")
    EmployeeParticipationDto toDto(EmployeeParticipation entity);

    List<EmployeeParticipationDto> toDtoList(List<EmployeeParticipation> entities);
}
