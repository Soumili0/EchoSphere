package com.ecosphere.repository;

import com.ecosphere.entity.Challenge;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ChallengeRepository extends JpaRepository<Challenge, Long> {

    @Query("SELECT c FROM Challenge c WHERE c.deleted = false AND " +
           "(:status IS NULL OR c.status = :status) AND " +
           "(:deptId IS NULL OR c.department.id = :deptId) AND " +
           "(:categoryId IS NULL OR c.category.id = :categoryId) AND " +
           "(:keyword IS NULL OR LOWER(c.title) LIKE LOWER(CONCAT('%',:keyword,'%')))")
    Page<Challenge> search(@Param("status") Challenge.Status status,
                           @Param("deptId") Long deptId,
                           @Param("categoryId") Long categoryId,
                           @Param("keyword") String keyword,
                           Pageable pageable);

    @Query("SELECT c FROM Challenge c WHERE c.deleted = false AND c.status = 'ACTIVE' AND " +
           "(c.deadline IS NULL OR c.deadline >= :today)")
    List<Challenge> findActiveChallenges(@Param("today") LocalDate today);

    @Query("SELECT COUNT(cp) FROM ChallengeParticipation cp WHERE cp.challenge.id = :id " +
           "AND cp.approvalStatus = 'APPROVED'")
    long countApprovedParticipants(@Param("id") Long challengeId);
}
