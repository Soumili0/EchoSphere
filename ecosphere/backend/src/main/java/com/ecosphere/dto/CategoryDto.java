package com.ecosphere.dto;

import com.ecosphere.entity.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryDto {
    private Long id;

    @NotBlank @Size(max = 150)
    private String name;

    @NotBlank @Size(max = 50)
    private String code;

    private Category.Type type;
    private String description;
    private Category.Status status;
}
