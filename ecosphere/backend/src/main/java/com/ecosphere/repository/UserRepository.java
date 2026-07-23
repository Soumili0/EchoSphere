package com.ecosphere.repository;

import com.ecosphere.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmailAndDeletedFalse(String email);
    Optional<User> findByEmployeeIdAndDeletedFalse(String employeeId);
    boolean existsByEmailAndDeletedFalse(String email);
    boolean existsByEmployeeIdAndDeletedFalse(String employeeId);

    @Query("SELECT u FROM User u WHERE u.deleted = false AND " +
           "(:name IS NULL OR LOWER(CONCAT(u.firstName,' ',u.lastName)) LIKE LOWER(CONCAT('%',:name,'%'))) AND " +
           "(:role IS NULL OR u.role = :role) AND " +
           "(:departmentId IS NULL OR u.department.id = :departmentId)")
    Page<User> search(@Param("name") String name,
                      @Param("role") User.Role role,
                      @Param("departmentId") Long departmentId,
                      Pageable pageable);

    @Query("SELECT u FROM User u WHERE u.department.id = :deptId AND u.deleted = false")
    List<User> findByDepartmentId(@Param("deptId") Long departmentId);

    @Query("SELECT u FROM User u WHERE u.deleted = false ORDER BY u.xpPoints DESC")
    List<User> findLeaderboard(Pageable pageable);

    @Query("SELECT u FROM User u WHERE u.department.id = :deptId AND u.deleted = false ORDER BY u.xpPoints DESC")
    List<User> findDepartmentLeaderboard(@Param("deptId") Long departmentId, Pageable pageable);
}
