package com.ecosphere.entity;

import com.ecosphere.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "diversity_metrics",
        indexes = @Index(name = "idx_dm_dept_year", columnList = "department_id, period_year"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DiversityMetric extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", foreignKey = @ForeignKey(name = "fk_dm_dept"))
    private Department department;

    @NotNull
    @Column(name = "period_year", nullable = false)
    private Integer periodYear;

    @Column(name = "period_quarter")
    private Integer periodQuarter;

    @Column(name = "total_employees", nullable = false)
    @Builder.Default
    private Integer totalEmployees = 0;

    @Column(name = "male_count", nullable = false)
    @Builder.Default
    private Integer maleCount = 0;

    @Column(name = "female_count", nullable = false)
    @Builder.Default
    private Integer femaleCount = 0;

    @Column(name = "other_count", nullable = false)
    @Builder.Default
    private Integer otherCount = 0;

    @Column(name = "minority_count", nullable = false)
    @Builder.Default
    private Integer minorityCount = 0;

    @Column(name = "disability_count", nullable = false)
    @Builder.Default
    private Integer disabilityCount = 0;

    @Column(name = "avg_tenure_months", precision = 6, scale = 2)
    private BigDecimal avgTenureMonths;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
