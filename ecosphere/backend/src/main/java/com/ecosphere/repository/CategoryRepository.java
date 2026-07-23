package com.ecosphere.repository;

import com.ecosphere.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByCodeAndDeletedFalse(String code);
    boolean existsByCodeAndDeletedFalse(String code);
    List<Category> findByTypeAndStatusAndDeletedFalse(Category.Type type, Category.Status status);
    List<Category> findByDeletedFalse();
}
