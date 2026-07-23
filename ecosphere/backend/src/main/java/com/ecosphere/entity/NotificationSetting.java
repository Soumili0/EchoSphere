package com.ecosphere.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "notification_settings",
        uniqueConstraints = @UniqueConstraint(name = "uq_ns_user", columnNames = "user_id"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_ns_user"))
    private User user;

    @Column(name = "badge_unlock", nullable = false)
    @Builder.Default
    private Boolean badgeUnlock = true;

    @Column(name = "csr_approval", nullable = false)
    @Builder.Default
    private Boolean csrApproval = true;

    @Column(name = "challenge_approval", nullable = false)
    @Builder.Default
    private Boolean challengeApproval = true;

    @Column(name = "policy_reminder", nullable = false)
    @Builder.Default
    private Boolean policyReminder = true;

    @Column(name = "compliance_issue", nullable = false)
    @Builder.Default
    private Boolean complianceIssue = true;

    @Column(name = "reward_redemption", nullable = false)
    @Builder.Default
    private Boolean rewardRedemption = true;

    @Column(name = "email_enabled", nullable = false)
    @Builder.Default
    private Boolean emailEnabled = true;

    @Column(name = "in_app_enabled", nullable = false)
    @Builder.Default
    private Boolean inAppEnabled = true;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
