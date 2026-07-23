package com.ecosphere.entity;

import com.ecosphere.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_issues",
        indexes = {
                @Index(name = "idx_ci_status", columnList = "status"),
                @Index(name = "idx_ci_owner", columnList = "owner_id"),
                @Index(name = "idx_ci_due", columnList = "due_date"),
                @Index(name = "idx_ci_overdue", columnList = "overdue_flagged")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceIssue extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "audit_id", foreignKey = @ForeignKey(name = "fk_ci_audit"))
    private Audit audit;

    @NotBlank
    @Size(max = 255)
    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @NotBlank
    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", nullable = false, length = 20)
    @Builder.Default
    private Severity severity = Severity.MEDIUM;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 30)
    private IssueCategory category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false, foreignKey = @ForeignKey(name = "fk_ci_owner"))
    private User owner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", foreignKey = @ForeignKey(name = "fk_ci_dept"))
    private Department department;

    @NotNull
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    @Column(name = "resolution_note", columnDefinition = "TEXT")
    private String resolutionNote;

    @Column(name = "overdue_flagged", nullable = false)
    @Builder.Default
    private Boolean overdueFlagged = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private Status status = Status.OPEN;

    public enum Severity { LOW, MEDIUM, HIGH, CRITICAL }
    public enum IssueCategory { ENVIRONMENTAL, SOCIAL, GOVERNANCE, FINANCIAL, IT, OTHER }
    public enum Status { OPEN, IN_PROGRESS, RESOLVED, CLOSED, OVERDUE }
}
