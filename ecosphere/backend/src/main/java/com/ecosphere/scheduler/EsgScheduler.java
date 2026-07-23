package com.ecosphere.scheduler;

import com.ecosphere.entity.*;
import com.ecosphere.repository.*;
import com.ecosphere.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class EsgScheduler {

    private final ComplianceIssueRepository complianceIssueRepository;
    private final PolicyAcknowledgementRepository ackRepository;
    private final EsgPolicyRepository policyRepository;
    private final NotificationRepository notificationRepository;
    private final NotificationService notificationService;

    /** Flag overdue compliance issues every Monday 08:00 */
    @Scheduled(cron = "${scheduling.compliance-check-cron}")
    @Transactional
    public void flagOverdueComplianceIssues() {
        List<ComplianceIssue> overdue = complianceIssueRepository.findOverdueUnflagged(LocalDate.now());
        if (overdue.isEmpty()) return;
        List<Long> ids = overdue.stream().map(ComplianceIssue::getId).collect(Collectors.toList());
        complianceIssueRepository.markAsOverdue(ids);
        log.info("Flagged {} overdue compliance issues", overdue.size());
        for (ComplianceIssue issue : overdue) {
            notificationService.send(issue.getOwner().getId(),
                    "⚠ Overdue: " + issue.getTitle(),
                    "Issue is past due date (" + issue.getDueDate() + "). Please resolve immediately.",
                    Notification.NotificationType.COMPLIANCE_ISSUE, "ComplianceIssue", issue.getId());
        }
    }

    /** Send policy acknowledgement reminders daily 09:00 */
    @Scheduled(cron = "${scheduling.policy-reminder-cron}")
    @Transactional
    public void sendPolicyReminders() {
        List<PolicyAcknowledgement> pending = ackRepository.findAllPending();
        log.info("Sending policy reminders for {} pending acknowledgements", pending.size());
        for (PolicyAcknowledgement ack : pending) {
            EsgPolicy policy = ack.getPolicy();
            if (policy.getStatus() != EsgPolicy.Status.ACTIVE) continue;
            notificationService.send(ack.getEmployee().getId(),
                    "Reminder: Acknowledge Policy – " + policy.getTitle(),
                    "Please acknowledge policy '" + policy.getPolicyCode() + "' at your earliest convenience.",
                    Notification.NotificationType.POLICY_REMINDER, "EsgPolicy", policy.getId());
        }
    }

    /** Clean up soft-deleted notifications nightly 02:00 */
    @Scheduled(cron = "${scheduling.notification-cleanup-cron}")
    @Transactional
    public void cleanupNotifications() {
        notificationRepository.purgeDeleted();
        log.debug("Notification cleanup complete");
    }
}
