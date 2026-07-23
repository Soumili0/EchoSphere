package com.ecosphere.dto;

import com.ecosphere.entity.RewardRedemption;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RewardRedemptionDto {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private Long rewardId;
    private String rewardName;
    private String rewardImageUrl;
    private Integer pointsDeducted;
    private LocalDateTime redeemedAt;
    private RewardRedemption.Status status;
    private Long fulfilledById;
    private String fulfilledByName;
    private LocalDateTime fulfilledAt;
    private String remarks;
}
