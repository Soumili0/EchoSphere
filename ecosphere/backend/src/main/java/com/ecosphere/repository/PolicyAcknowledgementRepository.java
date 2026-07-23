package com.ecosphere.repository;

import com.ecosphere.entity.PolicyAcknowledgement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PolicyAcknowledgementRepository extends JpaRepository<PolicyAcknowledgement, Long> {

    Optional<PolicyAcknowledgement> findByPolicyIdAndEmployeeIdAndDeletedFalse(Long policyId, Long employeeId);

    @Query("SELECT pa FROM PolicyAcknowledgement pa WHERE pa.policy.id = :policyId AND pa.deleted = false")
    List<PolicyAcknowledgement> findByPolicyId(@Param("policyId") Long policyId);

    @Query("SELECT pa FROM PolicyAcknowledgement pa WHERE pa.employee.id = :empId AND pa.deleted = false")
    List<PolicyAcknowledgement> findByEmployeeId(@Param("empId") Long employeeId);

    @Query("SELECT pa FROM PolicyAcknowledgement pa WHERE pa.status = 'PENDING' AND pa.deleted = false")
    List<PolicyAcknowledgement> findAllPending();

    @Query("SELECT COUNT(pa) FROM PolicyAcknowledgement pa WHERE pa.policy.id = :policyId " +
           "AND pa.status = 'ACKNOWLEDGED' AND pa.deleted = false")
    long countAcknowledged(@Param("policyId") Long policyId);
}
