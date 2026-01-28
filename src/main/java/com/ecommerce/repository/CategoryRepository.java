package com.ecommerce.repository;

import com.ecommerce.model.entity.Category;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

    // Find root categories (no parent)
    List<Category> findByParentCategoryIsNull();

    // Find sub categories of a parent
    List<Category> findByParentCategoryId(Integer parentId);

    // Search by name
    List<Category> findByNameContainingIgnoreCase(String name);

    // Fetch category with products (avoid N+1)
    @Query("""
           SELECT DISTINCT c FROM Category c
           LEFT JOIN FETCH c.products
           WHERE c.id = :id
           """)
    Optional<Category> findByIdWithProducts(@Param("id") Integer id);
}