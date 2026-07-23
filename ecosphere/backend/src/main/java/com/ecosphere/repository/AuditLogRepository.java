package com.ecosphere.repository;

import com.ecosphere.entity.AuditLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    @Query("SELECT al FROM AuditLog al WHERE " +
           "(:actorId IS NULL OR al.actor.id = :actorId) AND " +
           "(:entityType IS NULL OR al.entityType = :entityType)")
    Page<AuditLog> search(@Param("actorId") Long actorId,
                           @Param("entityType") String entityType,
                           Pageable pageable);
}
