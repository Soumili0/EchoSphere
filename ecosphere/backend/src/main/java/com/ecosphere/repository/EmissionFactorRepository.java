package com.ecosphere.repository;

import com.ecosphere.entity.EmissionFactor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmissionFactorRepository extends JpaRepository<EmissionFactor, Long> {

    List<EmissionFactor> findBySourceTypeAndStatusAndDeletedFalse(
            EmissionFactor.SourceType sourceType, EmissionFactor.Status status);

    @Query("SELECT ef FROM EmissionFactor ef WHERE ef.deleted = false AND " +
           "(:sourceType IS NULL OR ef.sourceType = :sourceType) AND " +
           "(:status IS NULL OR ef.status = :status) AND " +
           "(:keyword IS NULL OR LOWER(ef.name) LIKE LOWER(CONCAT('%',:keyword,'%')))")
    Page<EmissionFactor> search(@Param("sourceType") EmissionFactor.SourceType sourceType,
                                 @Param("status") EmissionFactor.Status status,
                                 @Param("keyword") String keyword,
                                 Pageable pageable);
}
