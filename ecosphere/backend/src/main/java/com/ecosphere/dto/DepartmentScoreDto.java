package com.ecosphere.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class DepartmentScoreDto {
    private Long id;
    private Long departmentId;
    private String departmentName;
    private Integer periodYear;
    private Integer periodMonth;
    private BigDecimal environmentalScore;
    private BigDecimal socialScore;
    private BigDecimal governanceScore;
    private BigDecimal totalScore;
    private LocalDateTime calculatedAt;
    private Integer rank;
}
