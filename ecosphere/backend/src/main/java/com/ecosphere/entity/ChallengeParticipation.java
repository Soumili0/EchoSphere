package com.ecosphere.entity;

import com.ecosphere.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "challenge_participations",
        uniqueConstraints = @UniqueConstraint(name = "uq_cp", columnNames = {"challenge_id", "employee_id"}),
        indexes = {
                @Index(name = "idx_cp_status", columnList = "approval_status"),
                @Index(name = "idx_cp_emp", columnList = "employee_id")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChallengeParticipation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "challenge_id", nullable = false, foreignKey = @ForeignKey(name = "fk_cp_ch"))
    private Challenge challenge;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false, foreignKey = @ForeignKey(name = "fk_cp_emp"))
    private User employee;

    @Min(0) @Max(100)
    @Column(name = "progress", nullable = false)
    @Builder.Default
    private Integer progress = 0;

    @Column(name = "proof_url", length = 500)
    private String proofUrl;

    @Column(name = "proof_file_name", length = 255)
    private String proofFileName;

    @Enumerated(EnumType.STRING)
    @Column(name = "approval_status", nullable = false, length = 20)
    @Builder.Default
    private ApprovalStatus approvalStatus = ApprovalStatus.PENDING;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by", foreignKey = @ForeignKey(name = "fk_cp_appr"))
    private User approvedBy;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;

    @Column(name = "xp_awarded", nullable = false)
    @Builder.Default
    private Integer xpAwarded = 0;

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    public enum ApprovalStatus { PENDING, APPROVED, REJECTED }
}
