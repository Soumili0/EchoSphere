package com.ecosphere.dto;

import com.ecosphere.entity.PolicyAcknowledgement;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PolicyAcknowledgementDto {
    private Long id;
    private Long policyId;
    private String policyTitle;
    private String policyCode;
    private Long employeeId;
    private String employeeName;
    private LocalDateTime acknowledgedAt;
    private PolicyAcknowledgement.Status status;
    private String ipAddress;
    private String remarks;
    private LocalDateTime createdAt;
}
