package com.ecosphere.service;

import com.ecosphere.dto.CsrActivityDto;
import com.ecosphere.dto.EmployeeParticipationDto;
import com.ecosphere.entity.*;
import com.ecosphere.exception.*;
import com.ecosphere.mapper.CsrActivityMapper;
import com.ecosphere.mapper.EmployeeParticipationMapper;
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

@Service
@RequiredArgsConstructor
public class CsrActivityService {

    private final CsrActivityRepository activityRepository;
    private final EmployeeParticipationRepository participationRepository;
    private final CategoryRepository categoryRepository;
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;
    private final CsrActivityMapper activityMapper;
    private final EmployeeParticipationMapper participationMapper;
    private final FileStorageService fileStorageService;
    private final NotificationService notificationService;
    private final BadgeService badgeService;

    @Transactional(readOnly = true)
    public Page<CsrActivityDto> search(CsrActivity.Status status, Long deptId,
                                        LocalDate from, LocalDate to, String keyword, Pageable pageable) {
        return activityRepository.search(status, deptId, from, to, keyword, pageable)
                .map(activityMapper::toDto);
    }

    @Transactional(readOnly = true)
    public CsrActivityDto findById(Long id) {
        return activityMapper.toDto(getActivityOrThrow(id));
    }

    @Transactional
    public CsrActivityDto create(CsrActivityDto dto) {
        CsrActivity entity = activityMapper.toEntity(dto);
        resolveActivityRelations(entity, dto);
        return activityMapper.toDto(activityRepository.save(entity));
    }

    @Transactional
    public CsrActivityDto update(Long id, CsrActivityDto dto) {
        CsrActivity entity = getActivityOrThrow(id);
        activityMapper.updateEntity(dto, entity);
        resolveActivityRelations(entity, dto);
        return activityMapper.toDto(activityRepository.save(entity));
    }

    @Transactional
    public CsrActivityDto updateStatus(Long id, CsrActivity.Status status) {
        CsrActivity entity = getActivityOrThrow(id);
        entity.setStatus(status);
        return activityMapper.toDto(activityRepository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        CsrActivity e = getActivityOrThrow(id);
        e.setDeleted(true);
        activityRepository.save(e);
    }

    @Transactional(readOnly = true)
    public Page<EmployeeParticipationDto> searchParticipations(Long employeeId, Long activityId,
            EmployeeParticipation.ApprovalStatus status, Pageable pageable) {
        return participationRepository.search(employeeId, activityId, status, pageable)
                .map(participationMapper::toDto);
    }

    @Transactional
    public EmployeeParticipationDto join(Long activityId, Long employeeId, MultipartFile proofFile) {
        CsrActivity activity = getActivityOrThrow(activityId);
        if (activity.getStatus() != CsrActivity.Status.ACTIVE)
            throw new BadRequestException("Activity is not active");
        if (participationRepository.existsByEmployeeIdAndActivityIdAndDeletedFalse(employeeId, activityId))
            throw new ConflictException("Already joined this activity");
        if (Boolean.TRUE.equals(activity.getEvidenceRequired()) && proofFile == null)
            throw new BadRequestException("Proof file is required for this activity");

        User employee = userRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("User", employeeId));
        EmployeeParticipation participation = EmployeeParticipation.builder()
                .employee(employee).activity(activity).build();
        if (proofFile != null && !proofFile.isEmpty()) {
            participation.setProofUrl(fileStorageService.storeProof(proofFile, "csr-proofs"));
            participation.setProofFileName(proofFile.getOriginalFilename());
        }
        return participationMapper.toDto(participationRepository.save(participation));
    }

    @Transactional
    public EmployeeParticipationDto approve(Long participationId, boolean approved, String remarks) {
        EmployeeParticipation p = participationRepository.findById(participationId)
                .filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("EmployeeParticipation", participationId));
        p.setApprovalStatus(approved ? EmployeeParticipation.ApprovalStatus.APPROVED
                : EmployeeParticipation.ApprovalStatus.REJECTED);
        p.setApprovedBy(userRepository.findById(SecurityUtils.getCurrentUserId()).orElse(null));
        p.setApprovedAt(LocalDateTime.now());
        p.setRemarks(remarks);
        if (approved) {
            int pts = p.getActivity().getPointsReward();
            p.setPointsEarned(pts);
            p.setCompletionDate(LocalDate.now());
            User emp = p.getEmployee();
            emp.setRedeemablePoints(emp.getRedeemablePoints() + pts);
            emp.setXpPoints(emp.getXpPoints() + pts);
            userRepository.save(emp);
            badgeService.checkAndAwardBadges(emp.getId());
        }
        participationRepository.save(p);
        String msg = approved ? "Your CSR participation was approved! +" + p.getPointsEarned() + " pts"
                : "Your CSR participation was not approved. " + (remarks != null ? remarks : "");
        notificationService.send(p.getEmployee().getId(), p.getActivity().getTitle(), msg,
                Notification.NotificationType.CSR_APPROVAL, "CsrActivity", p.getActivity().getId());
        return participationMapper.toDto(p);
    }

    private void resolveActivityRelations(CsrActivity entity, CsrActivityDto dto) {
        if (dto.getCategoryId() != null)
            entity.setCategory(categoryRepository.findById(dto.getCategoryId()).orElse(null));
        if (dto.getDepartmentId() != null)
            entity.setDepartment(departmentRepository.findById(dto.getDepartmentId()).orElse(null));
        if (dto.getOrganizerId() != null)
            entity.setOrganizer(userRepository.findById(dto.getOrganizerId()).orElse(null));
    }

    private CsrActivity getActivityOrThrow(Long id) {
        return activityRepository.findById(id)
                .filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("CsrActivity", id));
    }
}
