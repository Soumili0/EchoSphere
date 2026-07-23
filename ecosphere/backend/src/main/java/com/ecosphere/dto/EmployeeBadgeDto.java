package com.ecosphere.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EmployeeBadgeDto {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private Long badgeId;
    private String badgeName;
    private String badgeIconUrl;
    private String badgeCategory;
    private LocalDateTime awardedAt;
    private Boolean autoAwarded;
}
