package com.ecosphere.entity;

import com.ecosphere.common.entity.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "esg_policies",
        uniqueConstraints = @UniqueConstraint(name = "uq_policy_code", columnNames = "policy_code"),
        indexes = {
                @Index(name = "idx_policy_status", columnList = "status"),
                @Index(name = "idx_policy_category", columnList = "category")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EsgPolicy extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 255)
    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @NotBlank
    @Size(max = 100)
    @Column(name = "policy_code", nullable = false, length = 100)
    private String policyCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 30)
    private PolicyCategory category;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Size(max = 500)
    @Column(name = "document_url", length = 500)
    private String documentUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", foreignKey = @ForeignKey(name = "fk_policy_owner"))
    private User owner;

    @NotNull
    @Column(name = "effective_date", nullable = false)
    private LocalDate effectiveDate;

    @Column(name = "review_date")
    private LocalDate reviewDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "version", nullable = false, length = 20)
    @Builder.Default
    private String version = "1.0";

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    @Builder.Default
    private Status status = Status.DRAFT;

    @Column(name = "mandatory", nullable = false)
    @Builder.Default
    private Boolean mandatory = true;

    @OneToMany(mappedBy = "policy", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @Builder.Default
    private List<PolicyAcknowledgement> acknowledgements = new ArrayList<>();

    public enum PolicyCategory { ENVIRONMENTAL, SOCIAL, GOVERNANCE, GENERAL }
    public enum Status { DRAFT, ACTIVE, UNDER_REVIEW, EXPIRED, ARCHIVED }
}
