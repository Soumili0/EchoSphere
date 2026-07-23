package com.ecosphere.repository;

import com.ecosphere.entity.Badge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BadgeRepository extends JpaRepository<Badge, Long> {

    List<Badge> findByStatusAndDeletedFalse(Badge.Status status);

    @Query("SELECT b FROM Badge b WHERE b.deleted = false AND b.status = 'ACTIVE' AND " +
           "b.unlockRule = :rule AND b.ruleValue <= :value AND " +
           "b.id NOT IN (SELECT eb.badge.id FROM EmployeeBadge eb WHERE eb.employee.id = :empId)")
    List<Badge> findEligibleBadges(@Param("rule") Badge.UnlockRule rule,
                                   @Param("value") int value,
                                   @Param("empId") Long employeeId);
}
