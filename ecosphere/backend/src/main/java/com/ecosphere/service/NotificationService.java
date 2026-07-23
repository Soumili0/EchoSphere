package com.ecosphere.service;

import com.ecosphere.common.response.PageResponse;
import com.ecosphere.entity.Notification;
import com.ecosphere.entity.NotificationSetting;
import com.ecosphere.entity.User;
import com.ecosphere.exception.ResourceNotFoundException;
import com.ecosphere.repository.NotificationRepository;
import com.ecosphere.repository.NotificationSettingRepository;
import com.ecosphere.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationSettingRepository notificationSettingRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    @Async
    @Transactional
    public void send(Long recipientId, String title, String message,
                     Notification.NotificationType type, String refType, Long refId) {
        User recipient = userRepository.findById(recipientId).orElse(null);
        if (recipient == null) return;

        NotificationSetting settings = notificationSettingRepository.findByUserId(recipientId)
                .orElse(null);

        boolean shouldSendInApp = shouldSendInApp(settings, type);
        boolean shouldSendEmail = shouldSendEmail(settings, type);

        if (!shouldSendInApp && !shouldSendEmail) return;

        Notification.Channel channel = determineChannel(shouldSendInApp, shouldSendEmail);

        Notification notification = Notification.builder()
                .recipient(recipient)
                .title(title)
                .message(message)
                .type(type)
                .referenceType(refType)
                .referenceId(refId)
                .channel(channel)
                .build();
        notificationRepository.save(notification);

        if (shouldSendEmail) {
            sendEmailForType(recipient, title, message, type, refType, refId);
        }
    }

    private void sendEmailForType(User user, String title, String message,
                                   Notification.NotificationType type,
                                   String refType, Long refId) {
        switch (type) {
            case BADGE_UNLOCK ->
                emailService.sendBadgeUnlockEmail(user.getEmail(), user.getFullName(), title);
            case CSR_APPROVAL ->
                emailService.sendCsrApprovalEmail(user.getEmail(), user.getFullName(),
                        title, message.contains("approved"));
            case CHALLENGE_APPROVAL ->
                emailService.sendChallengeApprovalEmail(user.getEmail(), user.getFullName(),
                        title, message.contains("approved"));
            case COMPLIANCE_ISSUE ->
                emailService.sendComplianceIssueEmail(user.getEmail(), user.getFullName(), title, "HIGH");
            default ->
                log.debug("No email template for type: {}", type);
        }
    }

    @Transactional(readOnly = true)
    public PageResponse<Notification> getNotifications(Long userId, Pageable pageable) {
        Page<Notification> page = notificationRepository
                .findByRecipientIdAndDeletedFalseOrderByCreatedAtDesc(userId, pageable);
        return PageResponse.of(page);
    }

    @Transactional(readOnly = true)
    public long getUnreadCount(Long userId) {
        return notificationRepository.countByRecipientIdAndIsReadFalseAndDeletedFalse(userId);
    }

    @Transactional
    public void markAsRead(Long notificationId, Long userId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", notificationId));
        if (!notification.getRecipient().getId().equals(userId)) {
            throw new ResourceNotFoundException("Notification", notificationId);
        }
        notification.setIsRead(true);
        notification.setReadAt(java.time.LocalDateTime.now());
        notificationRepository.save(notification);
    }

    @Transactional
    public void markAllAsRead(Long userId) {
        notificationRepository.markAllAsRead(userId);
    }

    @Transactional
    public void delete(Long notificationId, Long userId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification", notificationId));
        notification.setDeleted(true);
        notificationRepository.save(notification);
    }

    @Transactional(readOnly = true)
    public NotificationSetting getSettings(Long userId) {
        return notificationSettingRepository.findByUserId(userId)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId)
                            .orElseThrow(() -> new ResourceNotFoundException("User", userId));
                    return NotificationSetting.builder().user(user).build();
                });
    }

    @Transactional
    public NotificationSetting updateSettings(Long userId, NotificationSetting updated) {
        NotificationSetting settings = notificationSettingRepository.findByUserId(userId)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId)
                            .orElseThrow(() -> new ResourceNotFoundException("User", userId));
                    return NotificationSetting.builder().user(user).build();
                });

        settings.setBadgeUnlock(updated.getBadgeUnlock());
        settings.setCsrApproval(updated.getCsrApproval());
        settings.setChallengeApproval(updated.getChallengeApproval());
        settings.setPolicyReminder(updated.getPolicyReminder());
        settings.setComplianceIssue(updated.getComplianceIssue());
        settings.setRewardRedemption(updated.getRewardRedemption());
        settings.setEmailEnabled(updated.getEmailEnabled());
        settings.setInAppEnabled(updated.getInAppEnabled());

        return notificationSettingRepository.save(settings);
    }

    private boolean shouldSendInApp(NotificationSetting s, Notification.NotificationType type) {
        if (s == null || !Boolean.TRUE.equals(s.getInAppEnabled())) return true;
        return switch (type) {
            case BADGE_UNLOCK -> Boolean.TRUE.equals(s.getBadgeUnlock());
            case CSR_APPROVAL -> Boolean.TRUE.equals(s.getCsrApproval());
            case CHALLENGE_APPROVAL -> Boolean.TRUE.equals(s.getChallengeApproval());
            case POLICY_REMINDER -> Boolean.TRUE.equals(s.getPolicyReminder());
            case COMPLIANCE_ISSUE -> Boolean.TRUE.equals(s.getComplianceIssue());
            case REWARD_REDEMPTION -> Boolean.TRUE.equals(s.getRewardRedemption());
            default -> true;
        };
    }

    private boolean shouldSendEmail(NotificationSetting s, Notification.NotificationType type) {
        if (s == null || !Boolean.TRUE.equals(s.getEmailEnabled())) return false;
        return shouldSendInApp(s, type);
    }

    private Notification.Channel determineChannel(boolean inApp, boolean email) {
        if (inApp && email) return Notification.Channel.BOTH;
        if (email) return Notification.Channel.EMAIL;
        return Notification.Channel.IN_APP;
    }
}
