package com.ecosphere.repository;

import com.ecosphere.entity.CarbonTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface CarbonTransactionRepository extends JpaRepository<CarbonTransaction, Long> {

    @Query("SELECT ct FROM CarbonTransaction ct WHERE ct.deleted = false AND " +
           "(:deptId IS NULL OR ct.department.id = :deptId) AND " +
           "(:from IS NULL OR ct.transactionDate >= :from) AND " +
           "(:to IS NULL OR ct.transactionDate <= :to) AND " +
           "(:sourceType IS NULL OR ct.sourceType = :sourceType)")
    Page<CarbonTransaction> search(@Param("deptId") Long deptId,
                                   @Param("from") LocalDate from,
                                   @Param("to") LocalDate to,
                                   @Param("sourceType") CarbonTransaction.SourceType sourceType,
                                   Pageable pageable);

    @Query("SELECT SUM(ct.emissionValue) FROM CarbonTransaction ct WHERE ct.deleted = false AND " +
           "ct.department.id = :deptId AND ct.transactionDate BETWEEN :from AND :to")
    BigDecimal sumEmissionsByDeptAndDateRange(@Param("deptId") Long deptId,
                                              @Param("from") LocalDate from,
                                              @Param("to") LocalDate to);

    @Query("SELECT SUM(ct.emissionValue) FROM CarbonTransaction ct WHERE ct.deleted = false AND " +
           "ct.transactionDate BETWEEN :from AND :to")
    BigDecimal sumAllEmissions(@Param("from") LocalDate from, @Param("to") LocalDate to);

    @Query("SELECT YEAR(ct.transactionDate) as yr, MONTH(ct.transactionDate) as mo, SUM(ct.emissionValue) as total " +
           "FROM CarbonTransaction ct WHERE ct.deleted = false AND ct.department.id = :deptId " +
           "GROUP BY YEAR(ct.transactionDate), MONTH(ct.transactionDate) ORDER BY yr, mo")
    List<Object[]> monthlyEmissionsByDept(@Param("deptId") Long deptId);
}
