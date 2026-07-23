package com.ecosphere.entity;

import com.ecosphere.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "employee_participations",
        uniqueConstraints = @UniqueConstraint(name = "uq_emp_part", columnNames = {"employee_id", "activity_id"}),
        indexes = {
                @Index(name = "idx_ep_status", columnList = "approval_status"),
                @Index(name = "idx_ep_emp", columnList = "employee_id")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeParticipation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false, foreignKey = @ForeignKey(name = "fk_ep_emp"))
    private User employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "activity_id", nullable = false, foreignKey = @ForeignKey(name = "fk_ep_act"))
    private CsrActivity activity;

    @Column(name = "proof_url", length = 500)
    private String proofUrl;

    @Column(name = "proof_file_name", length = 255)
    private String proofFileName;

    @Enumerated(EnumType.STRING)
    @Column(name = "approval_status", nullable = false, length = 20)
    @Builder.Default
    private ApprovalStatus approvalStatus = ApprovalStatus.PENDING;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by", foreignKey = @ForeignKey(name = "fk_ep_appr"))
    private User approvedBy;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;

    @Column(name = "points_earned", nullable = false)
    @Builder.Default
    private Integer pointsEarned = 0;

    @Column(name = "completion_date")
    private LocalDate completionDate;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    public enum ApprovalStatus { PENDING, APPROVED, REJECTED }
}
