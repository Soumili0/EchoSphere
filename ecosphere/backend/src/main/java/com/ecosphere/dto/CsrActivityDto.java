package com.ecosphere.dto;

import com.ecosphere.entity.CsrActivity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class CsrActivityDto {
    private Long id;

    @NotBlank
    private String title;

    private Long categoryId;
    private String categoryName;
    private String description;
    private Long organizerId;
    private String organizerName;
    private Long departmentId;
    private String departmentName;

    @NotNull
    private LocalDate activityDate;

    private LocalDate deadline;
    private Integer pointsReward;
    private Integer maxParticipants;
    private Boolean evidenceRequired;
    private CsrActivity.Status status;
    private Integer participantCount;
    private LocalDateTime createdAt;
}
