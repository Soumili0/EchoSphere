package com.ecosphere.controller;

import com.ecosphere.common.response.ApiResponse;
import com.ecosphere.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Dashboard", description = "ESG overview stats and department rankings")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/overview")
    @Operation(summary = "Get platform-wide ESG overview statistics")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getOverview() {
        return ResponseEntity.ok(ApiResponse.success(dashboardService.getOverviewStats()));
    }

    @GetMapping("/environmental")
    @Operation(summary = "Environmental stats (emissions trend, goals)")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getEnvironmentalStats(
            @RequestParam(required = false) Long departmentId,
            @RequestParam(defaultValue = "0") int year) {
        int y = year == 0 ? LocalDate.now().getYear() : year;
        return ResponseEntity.ok(ApiResponse.success(dashboardService.getEnvironmentalStats(departmentId, y)));
    }

    @GetMapping("/department-scores")
    @Operation(summary = "Department ESG score rankings")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getDepartmentScores(
            @RequestParam(defaultValue = "0") int year) {
        int y = year == 0 ? LocalDate.now().getYear() : year;
        return ResponseEntity.ok(ApiResponse.success(dashboardService.getDepartmentScores(y)));
    }
}
