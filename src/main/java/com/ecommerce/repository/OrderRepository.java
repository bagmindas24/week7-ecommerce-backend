package com.ecommerce.repository;

import com.ecommerce.model.entity.Order;
import com.ecommerce.model.enums.OrderStatus;
import com.ecommerce.model.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    // Orders of a user using entity relationship 
    Page<Order> findByUser(User user, Pageable pageable);

    // Find by status
    List<Order> findByStatus(OrderStatus status);

    // Date range filter
    @Query("SELECT o FROM Order o WHERE o.createdAt BETWEEN :start AND :end")
    List<Order> findOrdersBetweenDates(@Param("start") LocalDateTime start,
                                      @Param("end") LocalDateTime end);

    // Fetch order with items + products
    @Query("""
           SELECT o FROM Order o
           JOIN FETCH o.orderItems oi
           JOIN FETCH oi.product
           WHERE o.id = :orderId
           """)
    Optional<Order> findOrderWithItems(@Param("orderId") Integer orderId);

    // Fetch order with user
    @Query("""
           SELECT o FROM Order o
           JOIN FETCH o.user
           WHERE o.orderNumber = :orderNumber
           """)
    Optional<Order> findByOrderNumberWithUser(@Param("orderNumber") String orderNumber);

    // Native daily sales report
    @Query(value = """
            SELECT DATE(o.created_at) as order_date,
                   COUNT(*) as total_orders,
                   SUM(o.total_amount) as total_revenue
            FROM orders o
            GROUP BY DATE(o.created_at)
            ORDER BY order_date DESC
            """, nativeQuery = true)
    List<Object[]> getDailySalesReport();
}