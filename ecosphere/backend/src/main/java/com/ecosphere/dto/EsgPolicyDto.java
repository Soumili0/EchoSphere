package com.ecosphere.dto;

import com.ecosphere.entity.EsgPolicy;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class EsgPolicyDto {
    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    private String policyCode;

    @NotNull
    private EsgPolicy.PolicyCategory category;

    private String description;
    private String documentUrl;
    private Long ownerId;
    private String ownerName;

    @NotNull
    private LocalDate effectiveDate;

    private LocalDate reviewDate;
    private LocalDate expiryDate;
    private String version;
    private EsgPolicy.Status status;
    private Boolean mandatory;
    private Long acknowledgedCount;
    private Long totalEmployeeCount;
    private LocalDateTime createdAt;
}
