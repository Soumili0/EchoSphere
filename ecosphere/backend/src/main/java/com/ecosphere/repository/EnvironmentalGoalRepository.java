package com.ecosphere.repository;

import com.ecosphere.entity.EnvironmentalGoal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnvironmentalGoalRepository extends JpaRepository<EnvironmentalGoal, Long> {

    @Query("SELECT g FROM EnvironmentalGoal g WHERE g.deleted = false AND " +
           "(:deptId IS NULL OR g.department.id = :deptId) AND " +
           "(:status IS NULL OR g.status = :status)")
    Page<EnvironmentalGoal> search(@Param("deptId") Long deptId,
                                    @Param("status") EnvironmentalGoal.Status status,
                                    Pageable pageable);

    @Query("SELECT g FROM EnvironmentalGoal g WHERE g.deleted = false AND g.status = 'ACTIVE'")
    List<EnvironmentalGoal> findAllActive();
}
