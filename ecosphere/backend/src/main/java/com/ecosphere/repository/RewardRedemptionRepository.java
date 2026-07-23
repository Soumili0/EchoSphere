package com.ecosphere.repository;

import com.ecosphere.entity.RewardRedemption;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RewardRedemptionRepository extends JpaRepository<RewardRedemption, Long> {

    @Query("SELECT rr FROM RewardRedemption rr WHERE rr.deleted = false AND " +
           "(:empId IS NULL OR rr.employee.id = :empId) AND " +
           "(:status IS NULL OR rr.status = :status)")
    Page<RewardRedemption> search(@Param("empId") Long empId,
                                   @Param("status") RewardRedemption.Status status,
                                   Pageable pageable);
}
