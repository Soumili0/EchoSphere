package com.ecosphere.controller;

import com.ecosphere.common.response.ApiResponse;
import com.ecosphere.common.response.PageResponse;
import com.ecosphere.dto.*;
import com.ecosphere.entity.*;
import com.ecosphere.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/environmental")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Environmental", description = "Carbon tracking, emission factors, goals and products")
public class EnvironmentalController {

    private final EmissionFactorService emissionFactorService;
    private final CarbonTransactionService carbonTransactionService;
    private final EnvironmentalGoalService goalService;

    // Emission Factors
    @GetMapping("/emission-factors")
    @Operation(summary = "List emission factors")
    public ResponseEntity<ApiResponse<PageResponse<EmissionFactorDto>>> listEmissionFactors(
            @RequestParam(required = false) EmissionFactor.SourceType sourceType,
            @RequestParam(required = false) EmissionFactor.Status status,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = emissionFactorService.search(sourceType, status, keyword,
                PageRequest.of(page, size, Sort.by("name")));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @GetMapping("/emission-factors/{id}")
    public ResponseEntity<ApiResponse<EmissionFactorDto>> getEmissionFactor(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(emissionFactorService.findById(id)));
    }

    @PostMapping("/emission-factors")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<EmissionFactorDto>> createEmissionFactor(
            @Valid @RequestBody EmissionFactorDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Created", emissionFactorService.create(dto)));
    }

    @PutMapping("/emission-factors/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<EmissionFactorDto>> updateEmissionFactor(
            @PathVariable Long id, @Valid @RequestBody EmissionFactorDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", emissionFactorService.update(id, dto)));
    }

    @DeleteMapping("/emission-factors/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteEmissionFactor(@PathVariable Long id) {
        emissionFactorService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    // Carbon Transactions
    @GetMapping("/carbon-transactions")
    public ResponseEntity<ApiResponse<PageResponse<CarbonTransactionDto>>> listTransactions(
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(required = false) CarbonTransaction.SourceType sourceType,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = carbonTransactionService.search(departmentId, from, to, sourceType,
                PageRequest.of(page, size, Sort.by("transactionDate").descending()));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @GetMapping("/carbon-transactions/{id}")
    public ResponseEntity<ApiResponse<CarbonTransactionDto>> getTransaction(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(carbonTransactionService.findById(id)));
    }

    @PostMapping("/carbon-transactions")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<CarbonTransactionDto>> createTransaction(
            @Valid @RequestBody CarbonTransactionDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Transaction recorded", carbonTransactionService.create(dto)));
    }

    @PutMapping("/carbon-transactions/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<CarbonTransactionDto>> updateTransaction(
            @PathVariable Long id, @Valid @RequestBody CarbonTransactionDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", carbonTransactionService.update(id, dto)));
    }

    @DeleteMapping("/carbon-transactions/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteTransaction(@PathVariable Long id) {
        carbonTransactionService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    @GetMapping("/carbon-transactions/summary")
    @Operation(summary = "Get total emissions for a department")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getEmissionSummary(
            @RequestParam Long departmentId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        var total = carbonTransactionService.getDeptEmissions(departmentId, from, to);
        return ResponseEntity.ok(ApiResponse.success(Map.of(
                "departmentId", departmentId, "from", from, "to", to,
                "totalEmissions", total, "unit", "kgCO2e")));
    }

    // Environmental Goals
    @GetMapping("/goals")
    public ResponseEntity<ApiResponse<PageResponse<EnvironmentalGoalDto>>> listGoals(
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) EnvironmentalGoal.Status status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = goalService.search(departmentId, status, PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @GetMapping("/goals/{id}")
    public ResponseEntity<ApiResponse<EnvironmentalGoalDto>> getGoal(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(goalService.findById(id)));
    }

    @PostMapping("/goals")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<EnvironmentalGoalDto>> createGoal(
            @Valid @RequestBody EnvironmentalGoalDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Goal created", goalService.create(dto)));
    }

    @PutMapping("/goals/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<EnvironmentalGoalDto>> updateGoal(
            @PathVariable Long id, @Valid @RequestBody EnvironmentalGoalDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", goalService.update(id, dto)));
    }

    @PatchMapping("/goals/{id}/progress")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<EnvironmentalGoalDto>> updateGoalProgress(
            @PathVariable Long id, @RequestBody Map<String, BigDecimal> body) {
        return ResponseEntity.ok(ApiResponse.success("Progress updated",
                goalService.updateProgress(id, body.get("currentValue"))));
    }

    @DeleteMapping("/goals/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteGoal(@PathVariable Long id) {
        goalService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }
}
