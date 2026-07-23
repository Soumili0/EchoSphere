package com.ecosphere.entity;

import com.ecosphere.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 200)
    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Size(max = 100)
    @Column(name = "sku", length = 100)
    private String sku;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emission_factor_id", foreignKey = @ForeignKey(name = "fk_product_ef"))
    private EmissionFactor emissionFactor;

    @Column(name = "carbon_footprint", precision = 18, scale = 4)
    private BigDecimal carbonFootprint;

    @Column(name = "recyclable")
    @Builder.Default
    private Boolean recyclable = false;

    @Column(name = "sustainable_source")
    @Builder.Default
    private Boolean sustainableSource = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "esg_rating", length = 2)
    private EsgRating esgRating;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private Status status = Status.ACTIVE;

    public enum EsgRating { A, B, C, D, F }
    public enum Status { ACTIVE, INACTIVE }
}
