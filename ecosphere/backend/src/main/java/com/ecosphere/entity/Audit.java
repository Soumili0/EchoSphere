package com.ecosphere.entity;

import com.ecosphere.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "audits",
        uniqueConstraints = @UniqueConstraint(name = "uq_audit_code", columnNames = "audit_code"),
        indexes = {
                @Index(name = "idx_audit_status", columnList = "status"),
                @Index(name = "idx_audit_dept", columnList = "department_id"),
                @Index(name = "idx_audit_date", columnList = "audit_date")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Audit extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 255)
    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @NotBlank
    @Size(max = 100)
    @Column(name = "audit_code", nullable = false, length = 100)
    private String auditCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 30)
    private AuditCategory category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", foreignKey = @ForeignKey(name = "fk_audit_dept"))
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lead_auditor_id", foreignKey = @ForeignKey(name = "fk_audit_lead"))
    private User leadAuditor;

    @NotNull
    @Column(name = "audit_date", nullable = false)
    private LocalDate auditDate;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "findings", columnDefinition = "TEXT")
    private String findings;

    @Column(name = "recommendations", columnDefinition = "TEXT")
    private String recommendations;

    @Column(name = "score", precision = 5, scale = 2)
    private BigDecimal score;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private Status status = Status.PLANNED;

    @OneToMany(mappedBy = "audit", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @Builder.Default
    private List<ComplianceIssue> complianceIssues = new ArrayList<>();

    public enum AuditCategory { ENVIRONMENTAL, SOCIAL, GOVERNANCE, FINANCIAL, IT, OTHER }
    public enum Status { PLANNED, IN_PROGRESS, COMPLETED, CANCELLED }
}
