package com.ecosphere.dto;

import com.ecosphere.entity.EnvironmentalGoal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EnvironmentalGoalDto {
    private Long id;

    @NotBlank
    private String title;

    private String description;
    private Long departmentId;
    private String departmentName;

    @NotNull
    private BigDecimal targetValue;

    private BigDecimal currentValue;

    @NotBlank
    private String unit;

    @NotNull
    private EnvironmentalGoal.MetricType metricType;

    @NotNull
    private LocalDate startDate;

    @NotNull
    private LocalDate endDate;

    private EnvironmentalGoal.Status status;
    private Double progressPercent;
}
