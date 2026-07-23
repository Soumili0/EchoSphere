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
@Table(name = "emission_factors",
        indexes = {
                @Index(name = "idx_ef_source_type", columnList = "source_type"),
                @Index(name = "idx_ef_status", columnList = "status")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmissionFactor extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 200)
    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @NotBlank
    @Size(max = 100)
    @Column(name = "category", nullable = false, length = 100)
    private String category;

    @Enumerated(EnumType.STRING)
    @Column(name = "source_type", nullable = false, length = 30)
    private SourceType sourceType;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    @Column(name = "factor_value", nullable = false, precision = 18, scale = 6)
    private BigDecimal factorValue;

    @NotBlank
    @Size(max = 50)
    @Column(name = "unit", nullable = false, length = 50)
    private String unit;

    @Column(name = "co2_unit", nullable = false, length = 50)
    @Builder.Default
    private String co2Unit = "kgCO2e";

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "valid_from")
    private LocalDate validFrom;

    @Column(name = "valid_to")
    private LocalDate validTo;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private Status status = Status.ACTIVE;

    public enum SourceType { PURCHASE, MANUFACTURING, EXPENSE, FLEET, OTHER }
    public enum Status { ACTIVE, INACTIVE }
}
