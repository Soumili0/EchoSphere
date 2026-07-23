package com.ecosphere.controller;

import com.ecosphere.common.response.ApiResponse;
import com.ecosphere.common.response.PageResponse;
import com.ecosphere.dto.*;
import com.ecosphere.entity.*;
import com.ecosphere.security.SecurityUtils;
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
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/social")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Social", description = "CSR activities, employee participation and diversity metrics")
public class SocialController {

    private final CsrActivityService csrService;
    private final DiversityMetricService diversityService;

    @GetMapping("/csr-activities")
    @Operation(summary = "Search CSR activities")
    public ResponseEntity<ApiResponse<PageResponse<CsrActivityDto>>> listActivities(
            @RequestParam(required = false) CsrActivity.Status status,
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = csrService.search(status, departmentId, from, to, keyword,
                PageRequest.of(page, size, Sort.by("activityDate").descending()));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @GetMapping("/csr-activities/{id}")
    public ResponseEntity<ApiResponse<CsrActivityDto>> getActivity(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(csrService.findById(id)));
    }

    @PostMapping("/csr-activities")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','HR_MANAGER')")
    public ResponseEntity<ApiResponse<CsrActivityDto>> createActivity(@Valid @RequestBody CsrActivityDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Created", csrService.create(dto)));
    }

    @PutMapping("/csr-activities/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','HR_MANAGER')")
    public ResponseEntity<ApiResponse<CsrActivityDto>> updateActivity(
            @PathVariable Long id, @Valid @RequestBody CsrActivityDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", csrService.update(id, dto)));
    }

    @PatchMapping("/csr-activities/{id}/status")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','HR_MANAGER')")
    public ResponseEntity<ApiResponse<CsrActivityDto>> updateActivityStatus(
            @PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.success("Status updated",
                csrService.updateStatus(id, CsrActivity.Status.valueOf(body.get("status")))));
    }

    @DeleteMapping("/csr-activities/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteActivity(@PathVariable Long id) {
        csrService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    @GetMapping("/participations")
    public ResponseEntity<ApiResponse<PageResponse<EmployeeParticipationDto>>> listParticipations(
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) Long activityId,
            @RequestParam(required = false) EmployeeParticipation.ApprovalStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = csrService.searchParticipations(employeeId, activityId, status,
                PageRequest.of(page, size, Sort.by("createdAt").descending()));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @PostMapping(value = "/csr-activities/{id}/join",
            consumes = {MediaType.MULTIPART_FORM_DATA_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<ApiResponse<EmployeeParticipationDto>> joinActivity(
            @PathVariable Long id,
            @RequestParam(required = false) MultipartFile proof) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Joined", csrService.join(id, SecurityUtils.getCurrentUserId(), proof)));
    }

    @PatchMapping("/participations/{id}/approve")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','HR_MANAGER')")
    public ResponseEntity<ApiResponse<EmployeeParticipationDto>> approveParticipation(
            @PathVariable Long id, @RequestBody Map<String, Object> body) {
        boolean approved = Boolean.parseBoolean(body.get("approved").toString());
        String remarks = body.containsKey("remarks") ? body.get("remarks").toString() : null;
        return ResponseEntity.ok(ApiResponse.success("Processed", csrService.approve(id, approved, remarks)));
    }

    @GetMapping("/diversity-metrics")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','HR_MANAGER','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<Object>> getDiversityMetrics(
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) Integer year) {
        return ResponseEntity.ok(ApiResponse.success(diversityService.findAll(departmentId, year)));
    }

    @PostMapping("/diversity-metrics")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','HR_MANAGER')")
    public ResponseEntity<ApiResponse<DiversityMetricDto>> createMetric(
            @Valid @RequestBody DiversityMetricDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Created", diversityService.create(dto)));
    }

    @PutMapping("/diversity-metrics/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','HR_MANAGER')")
    public ResponseEntity<ApiResponse<DiversityMetricDto>> updateMetric(
            @PathVariable Long id, @Valid @RequestBody DiversityMetricDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", diversityService.update(id, dto)));
    }

    @DeleteMapping("/diversity-metrics/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteMetric(@PathVariable Long id) {
        diversityService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }
}
