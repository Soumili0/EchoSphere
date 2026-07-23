package com.ecosphere.service;

import com.ecosphere.dto.*;
import com.ecosphere.entity.*;
import com.ecosphere.exception.*;
import com.ecosphere.mapper.*;
import com.ecosphere.repository.*;
import com.ecosphere.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GovernanceService {

    private final EsgPolicyRepository policyRepository;
    private final PolicyAcknowledgementRepository ackRepository;
    private final AuditRepository auditRepository;
    private final ComplianceIssueRepository issueRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final EsgPolicyMapper policyMapper;
    private final AuditMapper auditMapper;
    private final ComplianceIssueMapper issueMapper;
    private final NotificationService notificationService;
    private final FileStorageService fileStorageService;

    // ── Policies ──────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public Page<EsgPolicyDto> searchPolicies(EsgPolicy.Status status,
            EsgPolicy.PolicyCategory category, String keyword, Pageable pageable) {
        return policyRepository.search(status, category, keyword, pageable)
                .map(p -> enrichPolicyDto(policyMapper.toDto(p), p));
    }

    @Transactional(readOnly = true)
    public EsgPolicyDto findPolicyById(Long id) {
        EsgPolicy p = getPolicyOrThrow(id);
        return enrichPolicyDto(policyMapper.toDto(p), p);
    }

    @Transactional
    public EsgPolicyDto createPolicy(EsgPolicyDto dto) {
        if (policyRepository.existsByPolicyCodeAndDeletedFalse(dto.getPolicyCode()))
            throw new ConflictException("Policy code already exists: " + dto.getPolicyCode());
        EsgPolicy entity = policyMapper.toEntity(dto);
        resolveOwner(entity, dto.getOwnerId());
        return policyMapper.toDto(policyRepository.save(entity));
    }

    @Transactional
    public EsgPolicyDto updatePolicy(Long id, EsgPolicyDto dto) {
        EsgPolicy entity = getPolicyOrThrow(id);
        policyMapper.updateEntity(dto, entity);
        resolveOwner(entity, dto.getOwnerId());
        return policyMapper.toDto(policyRepository.save(entity));
    }

    @Transactional
    public EsgPolicyDto uploadPolicyDocument(Long id, MultipartFile file) {
        EsgPolicy entity = getPolicyOrThrow(id);
        entity.setDocumentUrl(fileStorageService.store(file, "policy-docs"));
        return policyMapper.toDto(policyRepository.save(entity));
    }

    @Transactional
    public void deletePolicy(Long id) {
        EsgPolicy e = getPolicyOrThrow(id);
        e.setDeleted(true);
        policyRepository.save(e);
    }

    // ── Acknowledgements ──────────────────────────────────────────────────────

    @Transactional
    public PolicyAcknowledgementDto acknowledge(Long policyId, Long employeeId, String ipAddress) {
        EsgPolicy policy = getPolicyOrThrow(policyId);
        PolicyAcknowledgement ack = ackRepository
                .findByPolicyIdAndEmployeeIdAndDeletedFalse(policyId, employeeId)
                .orElseGet(() -> {
                    User emp = userRepository.findById(employeeId)
                            .orElseThrow(() -> new ResourceNotFoundException("User", employeeId));
                    return PolicyAcknowledgement.builder().policy(policy).employee(emp).build();
                });
        ack.setAcknowledgedAt(LocalDateTime.now());
        ack.setStatus(PolicyAcknowledgement.Status.ACKNOWLEDGED);
        ack.setIpAddress(ipAddress);
        ackRepository.save(ack);
        return toAckDto(ack);
    }

    @Transactional(readOnly = true)
    public List<PolicyAcknowledgementDto> getPolicyAcknowledgements(Long policyId) {
        return ackRepository.findByPolicyId(policyId).stream().map(this::toAckDto).toList();
    }

    @Transactional(readOnly = true)
    public List<PolicyAcknowledgementDto> getEmployeeAcknowledgements(Long employeeId) {
        return ackRepository.findByEmployeeId(employeeId).stream().map(this::toAckDto).toList();
    }

    // ── Audits ────────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public Page<AuditDto> searchAudits(Audit.Status status, Long deptId,
            Audit.AuditCategory category, LocalDate from, LocalDate to, Pageable pageable) {
        return auditRepository.search(status, deptId, category, from, to, pageable)
                .map(auditMapper::toDto);
    }

    @Transactional(readOnly = true)
    public AuditDto findAuditById(Long id) {
        return auditMapper.toDto(getAuditOrThrow(id));
    }

    @Transactional
    public AuditDto createAudit(AuditDto dto) {
        if (auditRepository.existsByAuditCodeAndDeletedFalse(dto.getAuditCode()))
            throw new ConflictException("Audit code already exists: " + dto.getAuditCode());
        Audit entity = auditMapper.toEntity(dto);
        resolveAuditRelations(entity, dto);
        return auditMapper.toDto(auditRepository.save(entity));
    }

    @Transactional
    public AuditDto updateAudit(Long id, AuditDto dto) {
        Audit entity = getAuditOrThrow(id);
        auditMapper.updateEntity(dto, entity);
        resolveAuditRelations(entity, dto);
        return auditMapper.toDto(auditRepository.save(entity));
    }

    @Transactional
    public void deleteAudit(Long id) {
        Audit e = getAuditOrThrow(id);
        e.setDeleted(true);
        auditRepository.save(e);
    }

    // ── Compliance Issues ─────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public Page<ComplianceIssueDto> searchIssues(ComplianceIssue.Status status,
            ComplianceIssue.Severity severity, Long ownerId, Long deptId, Pageable pageable) {
        return issueRepository.search(status, severity, ownerId, deptId, pageable)
                .map(issueMapper::toDto);
    }

    @Transactional(readOnly = true)
    public ComplianceIssueDto findIssueById(Long id) {
        return issueMapper.toDto(getIssueOrThrow(id));
    }

    @Transactional
    public ComplianceIssueDto createIssue(ComplianceIssueDto dto) {
        ComplianceIssue entity = issueMapper.toEntity(dto);
        resolveIssueRelations(entity, dto);
        ComplianceIssue saved = issueRepository.save(entity);
        notificationService.send(entity.getOwner().getId(),
                "New Compliance Issue: " + entity.getTitle(),
                "Severity: " + entity.getSeverity() + ". Due: " + entity.getDueDate(),
                Notification.NotificationType.COMPLIANCE_ISSUE, "ComplianceIssue", saved.getId());
        return issueMapper.toDto(saved);
    }

    @Transactional
    public ComplianceIssueDto updateIssue(Long id, ComplianceIssueDto dto) {
        ComplianceIssue entity = getIssueOrThrow(id);
        issueMapper.updateEntity(dto, entity);
        resolveIssueRelations(entity, dto);
        if (dto.getStatus() == ComplianceIssue.Status.RESOLVED && entity.getResolvedAt() == null)
            entity.setResolvedAt(LocalDateTime.now());
        return issueMapper.toDto(issueRepository.save(entity));
    }

    @Transactional
    public void deleteIssue(Long id) {
        ComplianceIssue e = getIssueOrThrow(id);
        e.setDeleted(true);
        issueRepository.save(e);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private EsgPolicyDto enrichPolicyDto(EsgPolicyDto dto, EsgPolicy policy) {
        dto.setAcknowledgedCount(ackRepository.countAcknowledged(policy.getId()));
        return dto;
    }

    private PolicyAcknowledgementDto toAckDto(PolicyAcknowledgement a) {
        PolicyAcknowledgementDto dto = new PolicyAcknowledgementDto();
        dto.setId(a.getId());
        dto.setPolicyId(a.getPolicy().getId());
        dto.setPolicyTitle(a.getPolicy().getTitle());
        dto.setPolicyCode(a.getPolicy().getPolicyCode());
        dto.setEmployeeId(a.getEmployee().getId());
        dto.setEmployeeName(a.getEmployee().getFullName());
        dto.setAcknowledgedAt(a.getAcknowledgedAt());
        dto.setStatus(a.getStatus());
        dto.setIpAddress(a.getIpAddress());
        dto.setRemarks(a.getRemarks());
        dto.setCreatedAt(a.getCreatedAt());
        return dto;
    }

    private void resolveOwner(EsgPolicy entity, Long ownerId) {
        if (ownerId != null) entity.setOwner(userRepository.findById(ownerId).orElse(null));
    }

    private void resolveAuditRelations(Audit entity, AuditDto dto) {
        if (dto.getDepartmentId() != null)
            entity.setDepartment(departmentRepository.findById(dto.getDepartmentId()).orElse(null));
        if (dto.getLeadAuditorId() != null)
            entity.setLeadAuditor(userRepository.findById(dto.getLeadAuditorId()).orElse(null));
    }

    private void resolveIssueRelations(ComplianceIssue entity, ComplianceIssueDto dto) {
        if (dto.getOwnerId() != null)
            entity.setOwner(userRepository.findById(dto.getOwnerId())
                    .orElseThrow(() -> new ResourceNotFoundException("User", dto.getOwnerId())));
        if (dto.getDepartmentId() != null)
            entity.setDepartment(departmentRepository.findById(dto.getDepartmentId()).orElse(null));
        if (dto.getAuditId() != null)
            entity.setAudit(auditRepository.findById(dto.getAuditId()).orElse(null));
    }

    private EsgPolicy getPolicyOrThrow(Long id) {
        return policyRepository.findById(id).filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("EsgPolicy", id));
    }

    private Audit getAuditOrThrow(Long id) {
        return auditRepository.findById(id).filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("Audit", id));
    }

    private ComplianceIssue getIssueOrThrow(Long id) {
        return issueRepository.findById(id).filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("ComplianceIssue", id));
    }
}
