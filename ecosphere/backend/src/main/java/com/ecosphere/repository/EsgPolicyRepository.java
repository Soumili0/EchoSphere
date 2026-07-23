package com.ecosphere.repository;

import com.ecosphere.entity.EsgPolicy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EsgPolicyRepository extends JpaRepository<EsgPolicy, Long> {

    Optional<EsgPolicy> findByPolicyCodeAndDeletedFalse(String policyCode);
    boolean existsByPolicyCodeAndDeletedFalse(String policyCode);

    @Query("SELECT p FROM EsgPolicy p WHERE p.deleted = false AND " +
           "(:status IS NULL OR p.status = :status) AND " +
           "(:category IS NULL OR p.category = :category) AND " +
           "(:keyword IS NULL OR LOWER(p.title) LIKE LOWER(CONCAT('%',:keyword,'%')))")
    Page<EsgPolicy> search(@Param("status") EsgPolicy.Status status,
                            @Param("category") EsgPolicy.PolicyCategory category,
                            @Param("keyword") String keyword,
                            Pageable pageable);

    @Query("SELECT p FROM EsgPolicy p WHERE p.deleted = false AND p.status = 'ACTIVE' " +
           "AND p.mandatory = true AND p.expiryDate > :today")
    List<EsgPolicy> findActiveMandatoryPolicies(@Param("today") LocalDate today);
}
