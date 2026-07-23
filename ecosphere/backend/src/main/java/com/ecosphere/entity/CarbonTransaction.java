package com.ecosphere.entity;

import com.ecosphere.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "carbon_transactions",
        uniqueConstraints = @UniqueConstraint(name = "uq_ct_ref_no", columnNames = "reference_no"),
        indexes = {
                @Index(name = "idx_ct_dept", columnList = "department_id"),
                @Index(name = "idx_ct_date", columnList = "transaction_date"),
                @Index(name = "idx_ct_source", columnList = "source_type")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarbonTransaction extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(name = "reference_no", nullable = false, length = 100)
    private String referenceNo;

    @Enumerated(EnumType.STRING)
    @Column(name = "source_type", nullable = false, length = 30)
    private SourceType sourceType;

    @Size(max = 100)
    @Column(name = "source_ref_id", length = 100)
    private String sourceRefId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", foreignKey = @ForeignKey(name = "fk_ct_dept"))
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emission_factor_id", foreignKey = @ForeignKey(name = "fk_ct_ef"))
    private EmissionFactor emissionFactor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", foreignKey = @ForeignKey(name = "fk_ct_prod"))
    private Product product;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    @Column(name = "quantity", nullable = false, precision = 18, scale = 4)
    private BigDecimal quantity;

    @NotBlank
    @Size(max = 50)
    @Column(name = "unit", nullable = false, length = 50)
    private String unit;

    @NotNull
    @Column(name = "emission_value", nullable = false, precision = 18, scale = 6)
    private BigDecimal emissionValue;

    @Column(name = "co2_unit", nullable = false, length = 50)
    @Builder.Default
    private String co2Unit = "kgCO2e";

    @NotNull
    @Column(name = "transaction_date", nullable = false)
    private LocalDate transactionDate;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "auto_calculated", nullable = false)
    @Builder.Default
    private Boolean autoCalculated = false;

    public enum SourceType { PURCHASE, MANUFACTURING, EXPENSE, FLEET, MANUAL }
}
