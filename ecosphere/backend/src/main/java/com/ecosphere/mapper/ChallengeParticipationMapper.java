package com.ecosphere.mapper;

import com.ecosphere.dto.ChallengeParticipationDto;
import com.ecosphere.entity.ChallengeParticipation;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ChallengeParticipationMapper {

    @Mapping(target = "challengeId",       source = "challenge.id")
    @Mapping(target = "challengeTitle",    source = "challenge.title")
    @Mapping(target = "challengeXpReward", source = "challenge.xpReward")
    @Mapping(target = "employeeId",        source = "employee.id")
    @Mapping(target = "employeeName",      expression = "java(entity.getEmployee() != null ? entity.getEmployee().getFullName() : null)")
    @Mapping(target = "employeeAvatar",    source = "employee.avatarUrl")
    @Mapping(target = "approvedById",      source = "approvedBy.id")
    @Mapping(target = "approvedByName",    expression = "java(entity.getApprovedBy() != null ? entity.getApprovedBy().getFullName() : null)")
    ChallengeParticipationDto toDto(ChallengeParticipation entity);

    List<ChallengeParticipationDto> toDtoList(List<ChallengeParticipation> entities);
}
