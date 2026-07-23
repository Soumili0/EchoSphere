package com.ecosphere.dto;

import com.ecosphere.entity.ComplianceIssue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ComplianceIssueDto {
    private Long id;
    private Long auditId;
    private String auditTitle;

    @NotBlank
    private String title;

    @NotBlank
    private String description;

    @NotNull
    private ComplianceIssue.Severity severity;

    @NotNull
    private ComplianceIssue.IssueCategory category;

    @NotNull
    private Long ownerId;

    private String ownerName;
    private Long departmentId;
    private String departmentName;

    @NotNull
    private LocalDate dueDate;

    private LocalDateTime resolvedAt;
    private String resolutionNote;
    private Boolean overdueFlagged;
    private ComplianceIssue.Status status;
    private LocalDateTime createdAt;
}
