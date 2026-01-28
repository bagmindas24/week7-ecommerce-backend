package com.ecommerce.repository;

import com.ecommerce.model.entity.User;
import com.ecommerce.model.enums.Role;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // Login
    Optional<User> findByEmail(String email);

    // Duplicate check
    boolean existsByEmail(String email);

    // Fetch user with orders
    @Query("""
           SELECT u FROM User u
           LEFT JOIN FETCH u.orders
           WHERE u.id = :userId
           """)
    Optional<User> findUserWithOrders(@Param("userId") Integer userId);

    
    List<User> findByRole(Role role);
}