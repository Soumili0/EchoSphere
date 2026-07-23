package com.ecosphere.repository;

import com.ecosphere.entity.CsrActivity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface CsrActivityRepository extends JpaRepository<CsrActivity, Long> {

    @Query("SELECT a FROM CsrActivity a WHERE a.deleted = false AND " +
           "(:status IS NULL OR a.status = :status) AND " +
           "(:deptId IS NULL OR a.department.id = :deptId) AND " +
           "(:from IS NULL OR a.activityDate >= :from) AND " +
           "(:to IS NULL OR a.activityDate <= :to) AND " +
           "(:keyword IS NULL OR LOWER(a.title) LIKE LOWER(CONCAT('%',:keyword,'%')))")
    Page<CsrActivity> search(@Param("status") CsrActivity.Status status,
                              @Param("deptId") Long deptId,
                              @Param("from") LocalDate from,
                              @Param("to") LocalDate to,
                              @Param("keyword") String keyword,
                              Pageable pageable);
}
