package com.ecosphere.repository;

import com.ecosphere.entity.DepartmentScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentScoreRepository extends JpaRepository<DepartmentScore, Long> {

    Optional<DepartmentScore> findByDepartmentIdAndPeriodYearAndPeriodMonth(
            Long deptId, Integer year, Integer month);

    @Query("SELECT ds FROM DepartmentScore ds WHERE ds.periodYear = :year ORDER BY ds.totalScore DESC")
    List<DepartmentScore> findRankingByYear(@Param("year") Integer year);

    @Query("SELECT ds FROM DepartmentScore ds WHERE ds.department.id = :deptId ORDER BY ds.periodYear DESC, ds.periodMonth DESC")
    List<DepartmentScore> findByDepartmentId(@Param("deptId") Long deptId);

    @Query("SELECT ds FROM DepartmentScore ds WHERE ds.periodYear = :year AND ds.periodMonth = :month ORDER BY ds.totalScore DESC")
    List<DepartmentScore> findLeaderboard(@Param("year") Integer year, @Param("month") Integer month);
}
