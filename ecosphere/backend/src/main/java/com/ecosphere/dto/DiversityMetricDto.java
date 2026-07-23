package com.ecosphere.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class DiversityMetricDto {
    private Long id;
    private Long departmentId;
    private String departmentName;

    @NotNull
    private Integer periodYear;

    private Integer periodQuarter;
    private Integer totalEmployees;
    private Integer maleCount;
    private Integer femaleCount;
    private Integer otherCount;
    private Integer minorityCount;
    private Integer disabilityCount;
    private BigDecimal avgTenureMonths;
    private String notes;

    // computed
    private Double genderDiversityPercent;
}
