package com.ecommerce.repository;

import com.ecommerce.model.entity.Payment;
import com.ecommerce.model.enums.PaymentStatus;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    // Find payment by order id
    Optional<Payment> findByOrderId(Integer orderId);

    // Find by transaction id
    Optional<Payment> findByTransactionId(String transactionId);

    // Find all payments by status
    List<Payment> findByStatus(PaymentStatus status);

    // Fetch payment with order 
    @Query("""
           SELECT p FROM Payment p
           JOIN FETCH p.order
           WHERE p.id = :id
           """)
    Optional<Payment> findByIdWithOrder(@Param("id") Integer id);
}