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

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class GamificationService {

    private final ChallengeRepository challengeRepository;
    private final ChallengeParticipationRepository participationRepository;
    private final RewardRepository rewardRepository;
    private final RewardRedemptionRepository redemptionRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final DepartmentRepository departmentRepository;
    private final ChallengeMapper challengeMapper;
    private final ChallengeParticipationMapper participationMapper;
    private final RewardMapper rewardMapper;
    private final FileStorageService fileStorageService;
    private final BadgeService badgeService;
    private final NotificationService notificationService;

    @Transactional(readOnly = true)
    public Page<ChallengeDto> searchChallenges(Challenge.Status status, Long deptId,
            Long categoryId, String keyword, Pageable pageable) {
        return challengeRepository.search(status, deptId, categoryId, keyword, pageable)
                .map(challengeMapper::toDto);
    }

    @Transactional(readOnly = true)
    public ChallengeDto findChallengeById(Long id) {
        return challengeMapper.toDto(getChallengeOrThrow(id));
    }

    @Transactional
    public ChallengeDto createChallenge(ChallengeDto dto) {
        Challenge entity = challengeMapper.toEntity(dto);
        entity.setCreatedByUser(userRepository.findById(SecurityUtils.getCurrentUserId()).orElse(null));
        resolveChallenge(entity, dto);
        return challengeMapper.toDto(challengeRepository.save(entity));
    }

    @Transactional
    public ChallengeDto updateChallenge(Long id, ChallengeDto dto) {
        Challenge entity = getChallengeOrThrow(id);
        challengeMapper.updateEntity(dto, entity);
        resolveChallenge(entity, dto);
        return challengeMapper.toDto(challengeRepository.save(entity));
    }

    @Transactional
    public ChallengeDto updateChallengeStatus(Long id, Challenge.Status status) {
        Challenge entity = getChallengeOrThrow(id);
        entity.setStatus(status);
        return challengeMapper.toDto(challengeRepository.save(entity));
    }

    @Transactional
    public void deleteChallenge(Long id) {
        Challenge e = getChallengeOrThrow(id);
        e.setDeleted(true);
        challengeRepository.save(e);
    }

    @Transactional(readOnly = true)
    public Page<ChallengeParticipationDto> searchParticipations(Long employeeId, Long challengeId,
            ChallengeParticipation.ApprovalStatus status, Pageable pageable) {
        return participationRepository.search(employeeId, challengeId, status, pageable)
                .map(participationMapper::toDto);
    }

    @Transactional
    public ChallengeParticipationDto joinChallenge(Long challengeId, Long employeeId, MultipartFile proofFile) {
        Challenge challenge = getChallengeOrThrow(challengeId);
        if (challenge.getStatus() != Challenge.Status.ACTIVE)
            throw new BadRequestException("Challenge is not active");
        if (participationRepository.existsByChallengeIdAndEmployeeIdAndDeletedFalse(challengeId, employeeId))
            throw new ConflictException("Already joined this challenge");
        if (Boolean.TRUE.equals(challenge.getEvidenceRequired()) && proofFile == null)
            throw new BadRequestException("Evidence file is required");
        User employee = userRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("User", employeeId));
        ChallengeParticipation p = ChallengeParticipation.builder()
                .challenge(challenge).employee(employee).build();
        if (proofFile != null && !proofFile.isEmpty()) {
            p.setProofUrl(fileStorageService.storeProof(proofFile, "challenge-proofs"));
            p.setProofFileName(proofFile.getOriginalFilename());
            p.setSubmittedAt(LocalDateTime.now());
        }
        return participationMapper.toDto(participationRepository.save(p));
    }

    @Transactional
    public ChallengeParticipationDto approveParticipation(Long participationId, boolean approved, String remarks) {
        ChallengeParticipation p = participationRepository.findById(participationId)
                .orElseThrow(() -> new ResourceNotFoundException("ChallengeParticipation", participationId));
        p.setApprovalStatus(approved ? ChallengeParticipation.ApprovalStatus.APPROVED
                : ChallengeParticipation.ApprovalStatus.REJECTED);
        p.setApprovedBy(userRepository.findById(SecurityUtils.getCurrentUserId()).orElse(null));
        p.setApprovedAt(LocalDateTime.now());
        p.setRemarks(remarks);
        if (approved) {
            int xp = p.getChallenge().getXpReward();
            p.setXpAwarded(xp);
            p.setProgress(100);
            User emp = p.getEmployee();
            emp.setXpPoints(emp.getXpPoints() + xp);
            emp.setRedeemablePoints(emp.getRedeemablePoints() + xp);
            userRepository.save(emp);
            badgeService.checkAndAwardBadges(emp.getId());
        }
        participationRepository.save(p);
        String msg = approved ? "Your challenge submission was approved! +" + p.getXpAwarded() + " XP"
                : "Your challenge submission was rejected. " + (remarks != null ? remarks : "");
        notificationService.send(p.getEmployee().getId(), p.getChallenge().getTitle(), msg,
                Notification.NotificationType.CHALLENGE_APPROVAL, "Challenge", p.getChallenge().getId());
        return participationMapper.toDto(p);
    }

    @Transactional(readOnly = true)
    public Page<RewardDto> searchRewards(Reward.Status status, String keyword, Pageable pageable) {
        return rewardRepository.search(status, keyword, pageable).map(rewardMapper::toDto);
    }

    @Transactional(readOnly = true)
    public RewardDto findRewardById(Long id) {
        return rewardMapper.toDto(getRewardOrThrow(id));
    }

    @Transactional
    public RewardDto createReward(RewardDto dto) {
        return rewardMapper.toDto(rewardRepository.save(rewardMapper.toEntity(dto)));
    }

    @Transactional
    public RewardDto updateReward(Long id, RewardDto dto) {
        Reward entity = getRewardOrThrow(id);
        rewardMapper.updateEntity(dto, entity);
        return rewardMapper.toDto(rewardRepository.save(entity));
    }

    @Transactional
    public void deleteReward(Long id) {
        Reward e = getRewardOrThrow(id);
        e.setDeleted(true);
        rewardRepository.save(e);
    }

    @Transactional
    public RewardRedemptionDto redeemReward(Long rewardId, Long employeeId) {
        Reward reward = getRewardOrThrow(rewardId);
        if (reward.getStatus() != Reward.Status.ACTIVE || reward.getStock() <= 0)
            throw new BadRequestException("Reward is not available or out of stock");
        User emp = userRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("User", employeeId));
        if (emp.getRedeemablePoints() < reward.getPointsRequired())
            throw new BadRequestException("Insufficient points. Required: " + reward.getPointsRequired()
                    + ", Available: " + emp.getRedeemablePoints());
        emp.setRedeemablePoints(emp.getRedeemablePoints() - reward.getPointsRequired());
        userRepository.save(emp);
        reward.setStock(reward.getStock() - 1);
        if (reward.getStock() == 0) reward.setStatus(Reward.Status.OUT_OF_STOCK);
        rewardRepository.save(reward);
        RewardRedemption redemption = RewardRedemption.builder()
                .employee(emp).reward(reward)
                .pointsDeducted(reward.getPointsRequired())
                .redeemedAt(LocalDateTime.now()).build();
        RewardRedemption saved = redemptionRepository.save(redemption);
        notificationService.send(employeeId, "Reward Redeemed: " + reward.getName(),
                "Your redemption is being processed. Points deducted: " + reward.getPointsRequired(),
                Notification.NotificationType.REWARD_REDEMPTION, "Reward", rewardId);
        return rewardMapper.toRedemptionDto(saved);
    }

    @Transactional(readOnly = true)
    public Page<RewardRedemptionDto> searchRedemptions(Long empId, RewardRedemption.Status status, Pageable pageable) {
        return redemptionRepository.search(empId, status, pageable).map(rewardMapper::toRedemptionDto);
    }

    @Transactional
    public RewardRedemptionDto fulfillRedemption(Long redemptionId) {
        RewardRedemption r = redemptionRepository.findById(redemptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Redemption", redemptionId));
        r.setStatus(RewardRedemption.Status.FULFILLED);
        r.setFulfilledBy(userRepository.findById(SecurityUtils.getCurrentUserId()).orElse(null));
        r.setFulfilledAt(LocalDateTime.now());
        return rewardMapper.toRedemptionDto(redemptionRepository.save(r));
    }

    private void resolveChallenge(Challenge entity, ChallengeDto dto) {
        if (dto.getCategoryId() != null)
            entity.setCategory(categoryRepository.findById(dto.getCategoryId()).orElse(null));
        if (dto.getDepartmentId() != null)
            entity.setDepartment(departmentRepository.findById(dto.getDepartmentId()).orElse(null));
    }

    private Challenge getChallengeOrThrow(Long id) {
        return challengeRepository.findById(id)
                .filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("Challenge", id));
    }

    private Reward getRewardOrThrow(Long id) {
        return rewardRepository.findById(id)
                .filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("Reward", id));
    }
}
