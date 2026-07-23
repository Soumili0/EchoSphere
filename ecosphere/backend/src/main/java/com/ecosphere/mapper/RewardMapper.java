package com.ecosphere.mapper;

import com.ecosphere.dto.RewardDto;
import com.ecosphere.dto.RewardRedemptionDto;
import com.ecosphere.entity.Reward;
import com.ecosphere.entity.RewardRedemption;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RewardMapper {

    RewardDto toDto(Reward entity);
    List<RewardDto> toDtoList(List<Reward> entities);
    Reward toEntity(RewardDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(RewardDto dto, @MappingTarget Reward entity);

    @Mapping(target = "employeeId",     source = "employee.id")
    @Mapping(target = "employeeName",   expression = "java(entity.getEmployee() != null ? entity.getEmployee().getFullName() : null)")
    @Mapping(target = "rewardId",       source = "reward.id")
    @Mapping(target = "rewardName",     source = "reward.name")
    @Mapping(target = "rewardImageUrl", source = "reward.imageUrl")
    @Mapping(target = "fulfilledById",  source = "fulfilledBy.id")
    @Mapping(target = "fulfilledByName", expression = "java(entity.getFulfilledBy() != null ? entity.getFulfilledBy().getFullName() : null)")
    RewardRedemptionDto toRedemptionDto(RewardRedemption entity);

    List<RewardRedemptionDto> toRedemptionDtoList(List<RewardRedemption> entities);
}
