package com.ecosphere.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EsgConfigurationDto {
    private Long id;

    @NotBlank
    private String configKey;

    @NotBlank
    private String configValue;

    private String description;
}
