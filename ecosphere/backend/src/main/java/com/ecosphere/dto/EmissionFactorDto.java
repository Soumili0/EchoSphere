package com.ecosphere.dto;

import com.ecosphere.entity.EmissionFactor;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EmissionFactorDto {
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String category;

    @NotNull
    private EmissionFactor.SourceType sourceType;

    @NotNull
    @DecimalMin("0.000001")
    private BigDecimal factorValue;

    @NotBlank
    private String unit;

    private String co2Unit;
    private String description;
    private LocalDate validFrom;
    private LocalDate validTo;
    private EmissionFactor.Status status;
}
