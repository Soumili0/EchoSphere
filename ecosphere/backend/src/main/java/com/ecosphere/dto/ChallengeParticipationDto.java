package com.ecosphere.dto;

import com.ecosphere.entity.ChallengeParticipation;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChallengeParticipationDto {
    private Long id;
    private Long challengeId;
    private String challengeTitle;
    private Integer challengeXpReward;
    private Long employeeId;
    private String employeeName;
    private String employeeAvatar;
    private Integer progress;
    private String proofUrl;
    private String proofFileName;
    private ChallengeParticipation.ApprovalStatus approvalStatus;
    private Long approvedById;
    private String approvedByName;
    private LocalDateTime approvedAt;
    private Integer xpAwarded;
    private LocalDateTime submittedAt;
    private String remarks;
    private LocalDateTime createdAt;
}
