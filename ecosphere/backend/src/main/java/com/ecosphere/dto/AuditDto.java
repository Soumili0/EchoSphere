package com.ecosphere.dto;

import com.ecosphere.entity.Audit;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class AuditDto {
    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    private String auditCode;

    @NotNull
    private Audit.AuditCategory category;

    private Long departmentId;
    private String departmentName;
    private Long leadAuditorId;
    private String leadAuditorName;

    @NotNull
    private LocalDate auditDate;

    private LocalDate startDate;
    private LocalDate endDate;
    private String findings;
    private String recommendations;
    private BigDecimal score;
    private Audit.Status status;
    private Integer issueCount;
    private LocalDateTime createdAt;
}
