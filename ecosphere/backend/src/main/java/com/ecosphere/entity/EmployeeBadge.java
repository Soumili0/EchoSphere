package com.ecosphere.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "employee_badges",
        uniqueConstraints = @UniqueConstraint(name = "uq_emp_badge", columnNames = {"employee_id", "badge_id"}),
        indexes = @Index(name = "idx_eb_emp", columnList = "employee_id"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeBadge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false, foreignKey = @ForeignKey(name = "fk_eb_emp"))
    private User employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "badge_id", nullable = false, foreignKey = @ForeignKey(name = "fk_eb_badge"))
    private Badge badge;

    @CreationTimestamp
    @Column(name = "awarded_at", nullable = false)
    private LocalDateTime awardedAt;

    @Column(name = "awarded_by", length = 100)
    private String awardedBy;

    @Column(name = "auto_awarded", nullable = false)
    @Builder.Default
    private Boolean autoAwarded = false;
}
