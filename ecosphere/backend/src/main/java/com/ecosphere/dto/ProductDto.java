package com.ecosphere.dto;

import com.ecosphere.entity.Product;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDto {
    private Long id;

    @NotBlank
    private String name;

    private String sku;
    private Long emissionFactorId;
    private String emissionFactorName;
    private BigDecimal carbonFootprint;
    private Boolean recyclable;
    private Boolean sustainableSource;
    private Product.EsgRating esgRating;
    private String description;
    private Product.Status status;
}
