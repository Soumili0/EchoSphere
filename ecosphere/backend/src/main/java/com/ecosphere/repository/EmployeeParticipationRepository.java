package com.ecosphere.repository;

import com.ecosphere.entity.EmployeeParticipation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeParticipationRepository extends JpaRepository<EmployeeParticipation, Long> {

    Optional<EmployeeParticipation> findByEmployeeIdAndActivityIdAndDeletedFalse(Long empId, Long actId);
    boolean existsByEmployeeIdAndActivityIdAndDeletedFalse(Long empId, Long actId);

    @Query("SELECT ep FROM EmployeeParticipation ep WHERE ep.deleted = false AND " +
           "(:employeeId IS NULL OR ep.employee.id = :employeeId) AND " +
           "(:activityId IS NULL OR ep.activity.id = :activityId) AND " +
           "(:status IS NULL OR ep.approvalStatus = :status)")
    Page<EmployeeParticipation> search(@Param("employeeId") Long employeeId,
                                       @Param("activityId") Long activityId,
                                       @Param("status") EmployeeParticipation.ApprovalStatus status,
                                       Pageable pageable);

    @Query("SELECT COUNT(ep) FROM EmployeeParticipation ep WHERE ep.employee.id = :empId " +
           "AND ep.approvalStatus = 'APPROVED' AND ep.deleted = false")
    long countApprovedByEmployee(@Param("empId") Long employeeId);
}
