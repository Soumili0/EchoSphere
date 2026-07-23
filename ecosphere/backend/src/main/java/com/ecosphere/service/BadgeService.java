package com.ecosphere.service;

import com.ecosphere.dto.BadgeDto;
import com.ecosphere.dto.EmployeeBadgeDto;
import com.ecosphere.entity.*;
import com.ecosphere.exception.*;
import com.ecosphere.mapper.BadgeMapper;
import com.ecosphere.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BadgeService {

    private final BadgeRepository badgeRepository;
    private final EmployeeBadgeRepository employeeBadgeRepository;
    private final UserRepository userRepository;
    private final ChallengeParticipationRepository challengeParticipationRepository;
    private final EmployeeParticipationRepository employeeParticipationRepository;
    private final BadgeMapper badgeMapper;
    private final NotificationService notificationService;

    @Transactional(readOnly = true)
    public List<BadgeDto> findAll() {
        return badgeMapper.toDtoList(badgeRepository.findByStatusAndDeletedFalse(Badge.Status.ACTIVE));
    }

    @Transactional(readOnly = true)
    public BadgeDto findById(Long id) {
        return badgeMapper.toDto(getOrThrow(id));
    }

    @Transactional
    public BadgeDto create(BadgeDto dto) {
        return badgeMapper.toDto(badgeRepository.save(badgeMapper.toEntity(dto)));
    }

    @Transactional
    public BadgeDto update(Long id, BadgeDto dto) {
        Badge entity = getOrThrow(id);
        badgeMapper.updateEntity(dto, entity);
        return badgeMapper.toDto(badgeRepository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        Badge e = getOrThrow(id);
        e.setDeleted(true);
        badgeRepository.save(e);
    }

    @Transactional(readOnly = true)
    public List<EmployeeBadgeDto> getEmployeeBadges(Long employeeId) {
        return badgeMapper.toEmployeeBadgeDtoList(employeeBadgeRepository.findByEmployeeId(employeeId));
    }

    @Transactional
    public EmployeeBadgeDto awardManually(Long employeeId, Long badgeId) {
        if (employeeBadgeRepository.existsByEmployeeIdAndBadgeId(employeeId, badgeId))
            throw new ConflictException("Employee already has this badge");
        User emp = userRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("User", employeeId));
        Badge badge = getOrThrow(badgeId);
        EmployeeBadge eb = EmployeeBadge.builder()
                .employee(emp).badge(badge).autoAwarded(false).awardedBy("MANUAL").build();
        return badgeMapper.toEmployeeBadgeDto(employeeBadgeRepository.save(eb));
    }

    @Async
    @Transactional
    public void checkAndAwardBadges(Long employeeId) {
        User emp = userRepository.findById(employeeId).orElse(null);
        if (emp == null) return;
        int xp = emp.getXpPoints();
        long challengeCount = challengeParticipationRepository.countApprovedByEmployee(employeeId);
        long csrCount = employeeParticipationRepository.countApprovedByEmployee(employeeId);
        awardEligible(emp, Badge.UnlockRule.XP_THRESHOLD, xp);
        awardEligible(emp, Badge.UnlockRule.CHALLENGE_COUNT, (int) challengeCount);
        awardEligible(emp, Badge.UnlockRule.CSR_COUNT, (int) csrCount);
    }

    private void awardEligible(User emp, Badge.UnlockRule rule, int value) {
        List<Badge> eligible = badgeRepository.findEligibleBadges(rule, value, emp.getId());
        for (Badge badge : eligible) {
            EmployeeBadge eb = EmployeeBadge.builder()
                    .employee(emp).badge(badge).autoAwarded(true).awardedBy("SYSTEM").build();
            employeeBadgeRepository.save(eb);
            log.info("Auto-awarded badge '{}' to user {}", badge.getName(), emp.getEmail());
            notificationService.send(emp.getId(),
                    "🎖 Badge Unlocked: " + badge.getName(),
                    "Congratulations! You've earned the '" + badge.getName() + "' badge.",
                    Notification.NotificationType.BADGE_UNLOCK, "Badge", badge.getId());
        }
    }

    private Badge getOrThrow(Long id) {
        return badgeRepository.findById(id)
                .filter(e -> !Boolean.TRUE.equals(e.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("Badge", id));
    }
}
