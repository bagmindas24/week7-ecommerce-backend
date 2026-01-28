package com.ecommerce.repository;

import com.ecommerce.model.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Pagination + active products
    Page<Product> findByIsActiveTrue(Pageable pageable);

    // Filter by Category 
    Page<Product> findByCategoryId(Integer categoryId, Pageable pageable);

    // Search by name
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);

    // Price range filter
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :min AND :max AND p.isActive = true")
    Page<Product> findByPriceRange(@Param("min") BigDecimal min,
                                   @Param("max") BigDecimal max,
                                   Pageable pageable);

    // Fetch product with category
    @Query("SELECT p FROM Product p JOIN FETCH p.category WHERE p.id = :id")
    Optional<Product> findByIdWithCategory(@Param("id") Integer id);

    // Only products in stock
    List<Product> findByStockGreaterThan(Integer stock);

    // Native query example
    @Query(value = """
            SELECT p.* FROM products p
            WHERE p.stock > 0
            ORDER BY p.created_at DESC
            LIMIT 10
            """, nativeQuery = true)
    List<Product> findTop10LatestInStock();
}