package com.ecosphere.controller;

import com.ecosphere.common.response.ApiResponse;
import com.ecosphere.common.response.PageResponse;
import com.ecosphere.dto.*;
import com.ecosphere.entity.*;
import com.ecosphere.security.SecurityUtils;
import com.ecosphere.service.GovernanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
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
import java.util.List;

@RestController
@RequestMapping("/governance")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Governance", description = "ESG policies, audits and compliance issues")
public class GovernanceController {

    private final GovernanceService governanceService;

    // Policies
    @GetMapping("/policies")
    public ResponseEntity<ApiResponse<PageResponse<EsgPolicyDto>>> listPolicies(
            @RequestParam(required = false) EsgPolicy.Status status,
            @RequestParam(required = false) EsgPolicy.PolicyCategory category,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = governanceService.searchPolicies(status, category, keyword,
                PageRequest.of(page, size, Sort.by("effectiveDate").descending()));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @GetMapping("/policies/{id}")
    public ResponseEntity<ApiResponse<EsgPolicyDto>> getPolicy(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(governanceService.findPolicyById(id)));
    }

    @PostMapping("/policies")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<EsgPolicyDto>> createPolicy(@Valid @RequestBody EsgPolicyDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Policy created", governanceService.createPolicy(dto)));
    }

    @PutMapping("/policies/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<EsgPolicyDto>> updatePolicy(
            @PathVariable Long id, @Valid @RequestBody EsgPolicyDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", governanceService.updatePolicy(id, dto)));
    }

    @PostMapping(value = "/policies/{id}/document", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<EsgPolicyDto>> uploadDocument(
            @PathVariable Long id, @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(ApiResponse.success("Uploaded",
                governanceService.uploadPolicyDocument(id, file)));
    }

    @DeleteMapping("/policies/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deletePolicy(@PathVariable Long id) {
        governanceService.deletePolicy(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    // Acknowledgements
    @PostMapping("/policies/{id}/acknowledge")
    public ResponseEntity<ApiResponse<PolicyAcknowledgementDto>> acknowledge(
            @PathVariable Long id, HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Acknowledged",
                governanceService.acknowledge(id, SecurityUtils.getCurrentUserId(), request.getRemoteAddr())));
    }

    @GetMapping("/policies/{id}/acknowledgements")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','AUDITOR')")
    public ResponseEntity<ApiResponse<List<PolicyAcknowledgementDto>>> getPolicyAcknowledgements(
            @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(governanceService.getPolicyAcknowledgements(id)));
    }

    @GetMapping("/my-acknowledgements")
    public ResponseEntity<ApiResponse<List<PolicyAcknowledgementDto>>> getMyAcknowledgements() {
        return ResponseEntity.ok(ApiResponse.success(
                governanceService.getEmployeeAcknowledgements(SecurityUtils.getCurrentUserId())));
    }

    // Audits
    @GetMapping("/audits")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','AUDITOR')")
    public ResponseEntity<ApiResponse<PageResponse<AuditDto>>> listAudits(
            @RequestParam(required = false) Audit.Status status,
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) Audit.AuditCategory category,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = governanceService.searchAudits(status, departmentId, category, from, to,
                PageRequest.of(page, size, Sort.by("auditDate").descending()));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @GetMapping("/audits/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','AUDITOR')")
    public ResponseEntity<ApiResponse<AuditDto>> getAudit(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(governanceService.findAuditById(id)));
    }

    @PostMapping("/audits")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','AUDITOR')")
    public ResponseEntity<ApiResponse<AuditDto>> createAudit(@Valid @RequestBody AuditDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Audit created", governanceService.createAudit(dto)));
    }

    @PutMapping("/audits/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','AUDITOR')")
    public ResponseEntity<ApiResponse<AuditDto>> updateAudit(
            @PathVariable Long id, @Valid @RequestBody AuditDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", governanceService.updateAudit(id, dto)));
    }

    @DeleteMapping("/audits/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteAudit(@PathVariable Long id) {
        governanceService.deleteAudit(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    // Compliance Issues
    @GetMapping("/compliance-issues")
    public ResponseEntity<ApiResponse<PageResponse<ComplianceIssueDto>>> listIssues(
            @RequestParam(required = false) ComplianceIssue.Status status,
            @RequestParam(required = false) ComplianceIssue.Severity severity,
            @RequestParam(required = false) Long ownerId,
            @RequestParam(required = false) Long departmentId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = governanceService.searchIssues(status, severity, ownerId, departmentId,
                PageRequest.of(page, size, Sort.by("dueDate").ascending()));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @GetMapping("/compliance-issues/{id}")
    public ResponseEntity<ApiResponse<ComplianceIssueDto>> getIssue(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(governanceService.findIssueById(id)));
    }

    @PostMapping("/compliance-issues")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','AUDITOR')")
    public ResponseEntity<ApiResponse<ComplianceIssueDto>> createIssue(
            @Valid @RequestBody ComplianceIssueDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Issue created", governanceService.createIssue(dto)));
    }

    @PutMapping("/compliance-issues/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','AUDITOR')")
    public ResponseEntity<ApiResponse<ComplianceIssueDto>> updateIssue(
            @PathVariable Long id, @Valid @RequestBody ComplianceIssueDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", governanceService.updateIssue(id, dto)));
    }

    @DeleteMapping("/compliance-issues/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteIssue(@PathVariable Long id) {
        governanceService.deleteIssue(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }
}
