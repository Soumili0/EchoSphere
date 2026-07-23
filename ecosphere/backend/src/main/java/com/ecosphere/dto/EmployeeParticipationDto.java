package com.ecosphere.dto;

import com.ecosphere.entity.EmployeeParticipation;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class EmployeeParticipationDto {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private String employeeAvatar;
    private Long activityId;
    private String activityTitle;
    private String proofUrl;
    private String proofFileName;
    private EmployeeParticipation.ApprovalStatus approvalStatus;
    private Long approvedById;
    private String approvedByName;
    private LocalDateTime approvedAt;
    private Integer pointsEarned;
    private LocalDate completionDate;
    private String remarks;
    private LocalDateTime createdAt;
}
