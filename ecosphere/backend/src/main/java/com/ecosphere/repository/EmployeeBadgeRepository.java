package com.ecosphere.repository;

import com.ecosphere.entity.EmployeeBadge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeBadgeRepository extends JpaRepository<EmployeeBadge, Long> {

    boolean existsByEmployeeIdAndBadgeId(Long employeeId, Long badgeId);

    @Query("SELECT eb FROM EmployeeBadge eb WHERE eb.employee.id = :empId ORDER BY eb.awardedAt DESC")
    List<EmployeeBadge> findByEmployeeId(@Param("empId") Long employeeId);
}
