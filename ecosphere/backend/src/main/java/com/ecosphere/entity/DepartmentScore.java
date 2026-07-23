package com.ecosphere.entity;

import com.ecosphere.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "department_scores",
        indexes = {
                @Index(name = "idx_ds_dept_year", columnList = "department_id, period_year"),
                @Index(name = "idx_ds_year_month", columnList = "period_year, period_month")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentScore extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false, foreignKey = @ForeignKey(name = "fk_ds_dept"))
    private Department department;

    @NotNull
    @Column(name = "period_year", nullable = false)
    private Integer periodYear;

    @Column(name = "period_month")
    private Integer periodMonth;

    @Column(name = "environmental_score", nullable = false, precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal environmentalScore = BigDecimal.ZERO;

    @Column(name = "social_score", nullable = false, precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal socialScore = BigDecimal.ZERO;

    @Column(name = "governance_score", nullable = false, precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal governanceScore = BigDecimal.ZERO;

    @Column(name = "total_score", nullable = false, precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal totalScore = BigDecimal.ZERO;

    @Column(name = "calculated_at", nullable = false)
    private LocalDateTime calculatedAt;
}
