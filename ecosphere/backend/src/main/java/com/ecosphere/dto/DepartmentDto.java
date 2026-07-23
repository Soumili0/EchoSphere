package com.ecosphere.dto;

import com.ecosphere.entity.Department;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DepartmentDto {
    private Long id;

    @NotBlank @Size(max = 150)
    private String name;

    @NotBlank @Size(max = 50)
    private String code;

    private String headName;
    private Long parentId;
    private String parentName;
    private Integer employeeCount;
    private Department.Status status;
}
