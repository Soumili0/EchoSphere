package com.ecosphere.repository;

import com.ecosphere.entity.ChallengeParticipation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ChallengeParticipationRepository extends JpaRepository<ChallengeParticipation, Long> {

    Optional<ChallengeParticipation> findByChallengeIdAndEmployeeIdAndDeletedFalse(
            Long challengeId, Long employeeId);

    boolean existsByChallengeIdAndEmployeeIdAndDeletedFalse(Long challengeId, Long employeeId);

    @Query("SELECT cp FROM ChallengeParticipation cp WHERE cp.deleted = false AND " +
           "(:employeeId IS NULL OR cp.employee.id = :employeeId) AND " +
           "(:challengeId IS NULL OR cp.challenge.id = :challengeId) AND " +
           "(:status IS NULL OR cp.approvalStatus = :status)")
    Page<ChallengeParticipation> search(@Param("employeeId") Long employeeId,
                                        @Param("challengeId") Long challengeId,
                                        @Param("status") ChallengeParticipation.ApprovalStatus status,
                                        Pageable pageable);

    @Query("SELECT COUNT(cp) FROM ChallengeParticipation cp WHERE cp.employee.id = :empId " +
           "AND cp.approvalStatus = 'APPROVED' AND cp.deleted = false")
    long countApprovedByEmployee(@Param("empId") Long employeeId);
}
