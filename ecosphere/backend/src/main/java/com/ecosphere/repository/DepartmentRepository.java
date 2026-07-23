package com.ecosphere.repository;

import com.ecosphere.entity.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Optional<Department> findByCodeAndDeletedFalse(String code);
    boolean existsByCodeAndDeletedFalse(String code);

    @Query("SELECT d FROM Department d WHERE d.deleted = false AND d.parent IS NULL")
    List<Department> findRootDepartments();

    @Query("SELECT d FROM Department d WHERE d.deleted = false ORDER BY d.name")
    List<Department> findAllActive();

    @Query("SELECT d FROM Department d WHERE d.deleted = false AND " +
           "(:name IS NULL OR LOWER(d.name) LIKE LOWER(CONCAT('%', :name, '%')))")
    Page<Department> searchByName(@Param("name") String name, Pageable pageable);

    @Query("SELECT d FROM Department d WHERE d.deleted = false AND d.status = 'ACTIVE'")
    List<Department> findAllActiveStatus();
}
