package com.ecosphere.repository;

import com.ecosphere.entity.DiversityMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiversityMetricRepository extends JpaRepository<DiversityMetric, Long> {

    @Query("SELECT dm FROM DiversityMetric dm WHERE dm.deleted = false AND " +
           "(:deptId IS NULL OR dm.department.id = :deptId) AND " +
           "(:year IS NULL OR dm.periodYear = :year)")
    List<DiversityMetric> findByDeptAndYear(@Param("deptId") Long deptId,
                                             @Param("year") Integer year);
}
