package com.ecosphere.mapper;

import com.ecosphere.dto.RewardDto;
import com.ecosphere.dto.RewardRedemptionDto;
import com.ecosphere.entity.Reward;
import com.ecosphere.entity.RewardRedemption;
import com.ecosphere.entity.User;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-24T01:55:00+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class RewardMapperImpl implements RewardMapper {

    @Override
    public RewardDto toDto(Reward entity) {
        if ( entity == null ) {
            return null;
        }

        RewardDto rewardDto = new RewardDto();

        rewardDto.setCategory( entity.getCategory() );
        rewardDto.setDescription( entity.getDescription() );
        rewardDto.setExpiryDate( entity.getExpiryDate() );
        rewardDto.setId( entity.getId() );
        rewardDto.setImageUrl( entity.getImageUrl() );
        rewardDto.setName( entity.getName() );
        rewardDto.setPointsRequired( entity.getPointsRequired() );
        rewardDto.setStatus( entity.getStatus() );
        rewardDto.setStock( entity.getStock() );

        return rewardDto;
    }

    @Override
    public List<RewardDto> toDtoList(List<Reward> entities) {
        if ( entities == null ) {
            return null;
        }

        List<RewardDto> list = new ArrayList<RewardDto>( entities.size() );
        for ( Reward reward : entities ) {
            list.add( toDto( reward ) );
        }

        return list;
    }

    @Override
    public Reward toEntity(RewardDto dto) {
        if ( dto == null ) {
            return null;
        }

        Reward.RewardBuilder reward = Reward.builder();

        reward.category( dto.getCategory() );
        reward.description( dto.getDescription() );
        reward.expiryDate( dto.getExpiryDate() );
        reward.id( dto.getId() );
        reward.imageUrl( dto.getImageUrl() );
        reward.name( dto.getName() );
        reward.pointsRequired( dto.getPointsRequired() );
        reward.status( dto.getStatus() );
        reward.stock( dto.getStock() );

        return reward.build();
    }

    @Override
    public void updateEntity(RewardDto dto, Reward entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getCategory() != null ) {
            entity.setCategory( dto.getCategory() );
        }
        if ( dto.getDescription() != null ) {
            entity.setDescription( dto.getDescription() );
        }
        if ( dto.getExpiryDate() != null ) {
            entity.setExpiryDate( dto.getExpiryDate() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getImageUrl() != null ) {
            entity.setImageUrl( dto.getImageUrl() );
        }
        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
        if ( dto.getPointsRequired() != null ) {
            entity.setPointsRequired( dto.getPointsRequired() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }
        if ( dto.getStock() != null ) {
            entity.setStock( dto.getStock() );
        }
    }

    @Override
    public RewardRedemptionDto toRedemptionDto(RewardRedemption entity) {
        if ( entity == null ) {
            return null;
        }

        RewardRedemptionDto rewardRedemptionDto = new RewardRedemptionDto();

        rewardRedemptionDto.setEmployeeId( entityEmployeeId( entity ) );
        rewardRedemptionDto.setRewardId( entityRewardId( entity ) );
        rewardRedemptionDto.setRewardName( entityRewardName( entity ) );
        rewardRedemptionDto.setRewardImageUrl( entityRewardImageUrl( entity ) );
        rewardRedemptionDto.setFulfilledById( entityFulfilledById( entity ) );
        rewardRedemptionDto.setFulfilledAt( entity.getFulfilledAt() );
        rewardRedemptionDto.setId( entity.getId() );
        rewardRedemptionDto.setPointsDeducted( entity.getPointsDeducted() );
        rewardRedemptionDto.setRedeemedAt( entity.getRedeemedAt() );
        rewardRedemptionDto.setRemarks( entity.getRemarks() );
        rewardRedemptionDto.setStatus( entity.getStatus() );

        rewardRedemptionDto.setEmployeeName( entity.getEmployee() != null ? entity.getEmployee().getFullName() : null );
        rewardRedemptionDto.setFulfilledByName( entity.getFulfilledBy() != null ? entity.getFulfilledBy().getFullName() : null );

        return rewardRedemptionDto;
    }

    @Override
    public List<RewardRedemptionDto> toRedemptionDtoList(List<RewardRedemption> entities) {
        if ( entities == null ) {
            return null;
        }

        List<RewardRedemptionDto> list = new ArrayList<RewardRedemptionDto>( entities.size() );
        for ( RewardRedemption rewardRedemption : entities ) {
            list.add( toRedemptionDto( rewardRedemption ) );
        }

        return list;
    }

    private Long entityEmployeeId(RewardRedemption rewardRedemption) {
        if ( rewardRedemption == null ) {
            return null;
        }
        User employee = rewardRedemption.getEmployee();
        if ( employee == null ) {
            return null;
        }
        Long id = employee.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityRewardId(RewardRedemption rewardRedemption) {
        if ( rewardRedemption == null ) {
            return null;
        }
        Reward reward = rewardRedemption.getReward();
        if ( reward == null ) {
            return null;
        }
        Long id = reward.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityRewardName(RewardRedemption rewardRedemption) {
        if ( rewardRedemption == null ) {
            return null;
        }
        Reward reward = rewardRedemption.getReward();
        if ( reward == null ) {
            return null;
        }
        String name = reward.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private String entityRewardImageUrl(RewardRedemption rewardRedemption) {
        if ( rewardRedemption == null ) {
            return null;
        }
        Reward reward = rewardRedemption.getReward();
        if ( reward == null ) {
            return null;
        }
        String imageUrl = reward.getImageUrl();
        if ( imageUrl == null ) {
            return null;
        }
        return imageUrl;
    }

    private Long entityFulfilledById(RewardRedemption rewardRedemption) {
        if ( rewardRedemption == null ) {
            return null;
        }
        User fulfilledBy = rewardRedemption.getFulfilledBy();
        if ( fulfilledBy == null ) {
            return null;
        }
        Long id = fulfilledBy.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
