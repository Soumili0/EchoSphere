package com.ecosphere.repository;

import com.ecosphere.entity.ComplianceIssue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ComplianceIssueRepository extends JpaRepository<ComplianceIssue, Long> {

    @Query("SELECT ci FROM ComplianceIssue ci WHERE ci.deleted = false AND " +
           "(:status IS NULL OR ci.status = :status) AND " +
           "(:severity IS NULL OR ci.severity = :severity) AND " +
           "(:ownerId IS NULL OR ci.owner.id = :ownerId) AND " +
           "(:deptId IS NULL OR ci.department.id = :deptId)")
    Page<ComplianceIssue> search(@Param("status") ComplianceIssue.Status status,
                                  @Param("severity") ComplianceIssue.Severity severity,
                                  @Param("ownerId") Long ownerId,
                                  @Param("deptId") Long deptId,
                                  Pageable pageable);

    @Query("SELECT ci FROM ComplianceIssue ci WHERE ci.deleted = false AND " +
           "ci.status IN ('OPEN','IN_PROGRESS') AND ci.dueDate < :today AND ci.overdueFlagged = false")
    List<ComplianceIssue> findOverdueUnflagged(@Param("today") LocalDate today);

    @Modifying
    @Query("UPDATE ComplianceIssue ci SET ci.overdueFlagged = true, ci.status = 'OVERDUE' " +
           "WHERE ci.id IN :ids")
    void markAsOverdue(@Param("ids") List<Long> ids);
}
