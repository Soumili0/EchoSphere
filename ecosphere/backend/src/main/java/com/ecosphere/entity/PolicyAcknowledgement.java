package com.ecosphere.entity;

import com.ecosphere.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "policy_acknowledgements",
        uniqueConstraints = @UniqueConstraint(name = "uq_pol_ack", columnNames = {"policy_id", "employee_id"}),
        indexes = @Index(name = "idx_pa_status", columnList = "status"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PolicyAcknowledgement extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "policy_id", nullable = false, foreignKey = @ForeignKey(name = "fk_pa_policy"))
    private EsgPolicy policy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false, foreignKey = @ForeignKey(name = "fk_pa_emp"))
    private User employee;

    @Column(name = "acknowledged_at")
    private LocalDateTime acknowledgedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private Status status = Status.PENDING;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    public enum Status { PENDING, ACKNOWLEDGED, OVERDUE }
}
