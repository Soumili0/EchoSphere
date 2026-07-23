package com.ecosphere.dto;

import com.ecosphere.entity.CarbonTransaction;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class CarbonTransactionDto {
    private Long id;
    private String referenceNo;

    @NotNull
    private CarbonTransaction.SourceType sourceType;

    private String sourceRefId;
    private Long departmentId;
    private String departmentName;
    private Long emissionFactorId;
    private String emissionFactorName;
    private Long productId;
    private String productName;

    @NotNull @DecimalMin("0.000001")
    private BigDecimal quantity;

    @NotBlank
    private String unit;

    private BigDecimal emissionValue;
    private String co2Unit;

    @NotNull
    private LocalDate transactionDate;

    private String notes;
    private Boolean autoCalculated;
    private LocalDateTime createdAt;
}
