package com.ecosphere.repository;

import com.ecosphere.entity.Audit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface AuditRepository extends JpaRepository<Audit, Long> {

    boolean existsByAuditCodeAndDeletedFalse(String auditCode);

    @Query("SELECT a FROM Audit a WHERE a.deleted = false AND " +
           "(:status IS NULL OR a.status = :status) AND " +
           "(:deptId IS NULL OR a.department.id = :deptId) AND " +
           "(:category IS NULL OR a.category = :category) AND " +
           "(:from IS NULL OR a.auditDate >= :from) AND " +
           "(:to IS NULL OR a.auditDate <= :to)")
    Page<Audit> search(@Param("status") Audit.Status status,
                       @Param("deptId") Long deptId,
                       @Param("category") Audit.AuditCategory category,
                       @Param("from") LocalDate from,
                       @Param("to") LocalDate to,
                       Pageable pageable);
}
