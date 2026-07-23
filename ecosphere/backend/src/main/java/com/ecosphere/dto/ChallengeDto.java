package com.ecosphere.dto;

import com.ecosphere.entity.Challenge;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ChallengeDto {
    private Long id;

    @NotBlank
    private String title;

    private Long categoryId;
    private String categoryName;
    private String description;

    @Min(0)
    private Integer xpReward;

    private Challenge.Difficulty difficulty;
    private Boolean evidenceRequired;
    private LocalDate deadline;
    private Long departmentId;
    private String departmentName;
    private Long createdByUserId;
    private String createdByUserName;
    private Challenge.Status status;
    private Integer participantCount;
    private Integer approvedCount;
    private LocalDateTime createdAt;
}
