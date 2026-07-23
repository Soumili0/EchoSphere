package com.ecosphere.controller;

import com.ecosphere.common.response.ApiResponse;
import com.ecosphere.dto.CategoryDto;
import com.ecosphere.dto.DepartmentDto;
import com.ecosphere.dto.EsgConfigurationDto;
import com.ecosphere.entity.Category;
import com.ecosphere.entity.EsgConfiguration;
import com.ecosphere.exception.ResourceNotFoundException;
import com.ecosphere.repository.CategoryRepository;
import com.ecosphere.repository.EsgConfigurationRepository;
import com.ecosphere.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/settings")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Settings", description = "Departments, categories and ESG configuration")
public class SettingsController {

    private final DepartmentService departmentService;
    private final CategoryRepository categoryRepository;
    private final EsgConfigurationRepository configRepository;

    // Departments
    @GetMapping("/departments")
    @Operation(summary = "List departments with pagination")
    public ResponseEntity<ApiResponse<List<DepartmentDto>>> listDepartments(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {
        return ResponseEntity.ok(ApiResponse.success(
                departmentService.search(name, PageRequest.of(page, size, Sort.by("name"))).getContent()));
    }

    @GetMapping("/departments/all")
    @Operation(summary = "Flat list of all active departments (for dropdowns)")
    public ResponseEntity<ApiResponse<List<DepartmentDto>>> getAllDepartments() {
        return ResponseEntity.ok(ApiResponse.success(departmentService.findAll()));
    }

    @GetMapping("/departments/{id}")
    public ResponseEntity<ApiResponse<DepartmentDto>> getDepartment(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(departmentService.findById(id)));
    }

    @PostMapping("/departments")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<DepartmentDto>> createDepartment(@Valid @RequestBody DepartmentDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Created", departmentService.create(dto)));
    }

    @PutMapping("/departments/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<DepartmentDto>> updateDepartment(
            @PathVariable Long id, @Valid @RequestBody DepartmentDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", departmentService.update(id, dto)));
    }

    @DeleteMapping("/departments/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteDepartment(@PathVariable Long id) {
        departmentService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    // Categories
    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<CategoryDto>>> listCategories(
            @RequestParam(required = false) Category.Type type) {
        List<Category> cats = type != null
                ? categoryRepository.findByTypeAndStatusAndDeletedFalse(type, Category.Status.ACTIVE)
                : categoryRepository.findByDeletedFalse();
        return ResponseEntity.ok(ApiResponse.success(cats.stream().map(this::toCategoryDto).collect(Collectors.toList())));
    }

    @PostMapping("/categories")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<CategoryDto>> createCategory(@Valid @RequestBody CategoryDto dto) {
        Category entity = new Category();
        entity.setName(dto.getName());
        entity.setCode(dto.getCode());
        entity.setType(dto.getType());
        entity.setDescription(dto.getDescription());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Created", toCategoryDto(categoryRepository.save(entity))));
    }

    @PutMapping("/categories/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<CategoryDto>> updateCategory(
            @PathVariable Long id, @Valid @RequestBody CategoryDto dto) {
        Category entity = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", id));
        entity.setName(dto.getName());
        entity.setCode(dto.getCode());
        entity.setType(dto.getType());
        entity.setDescription(dto.getDescription());
        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : Category.Status.ACTIVE);
        return ResponseEntity.ok(ApiResponse.success("Updated", toCategoryDto(categoryRepository.save(entity))));
    }

    @DeleteMapping("/categories/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable Long id) {
        Category entity = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", id));
        entity.setDeleted(true);
        categoryRepository.save(entity);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    // ESG Configuration
    @GetMapping("/esg-config")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<List<EsgConfigurationDto>>> getConfig() {
        return ResponseEntity.ok(ApiResponse.success(
                configRepository.findAll().stream().map(this::toConfigDto).collect(Collectors.toList())));
    }

    @PutMapping("/esg-config/{key}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<EsgConfigurationDto>> updateConfig(
            @PathVariable String key, @RequestBody EsgConfigurationDto dto) {
        EsgConfiguration config = configRepository.findByConfigKey(key).orElseGet(() -> {
            EsgConfiguration c = new EsgConfiguration();
            c.setConfigKey(key);
            return c;
        });
        config.setConfigValue(dto.getConfigValue());
        config.setDescription(dto.getDescription());
        return ResponseEntity.ok(ApiResponse.success("Updated", toConfigDto(configRepository.save(config))));
    }

    private CategoryDto toCategoryDto(Category c) {
        CategoryDto dto = new CategoryDto();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setCode(c.getCode());
        dto.setType(c.getType());
        dto.setDescription(c.getDescription());
        dto.setStatus(c.getStatus());
        return dto;
    }

    private EsgConfigurationDto toConfigDto(EsgConfiguration c) {
        EsgConfigurationDto dto = new EsgConfigurationDto();
        dto.setId(c.getId());
        dto.setConfigKey(c.getConfigKey());
        dto.setConfigValue(c.getConfigValue());
        dto.setDescription(c.getDescription());
        return dto;
    }
}
