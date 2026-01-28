package com.ecommerce.service;

import com.ecommerce.exception.InsufficientStockException;
import com.ecommerce.model.dto.OrderDTO;
import com.ecommerce.model.entity.*;
import com.ecommerce.model.enums.OrderStatus;
import com.ecommerce.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Transactional
    public Order createOrder(OrderDTO orderDTO) {

        User user = userRepository.findById(orderDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = Order.builder()
                .orderNumber("ORD-" + UUID.randomUUID().toString().substring(0, 8))
                .user(user)
                .status(OrderStatus.PENDING)
                .shippingAddress(orderDTO.getShippingAddress())
                .totalAmount(BigDecimal.ZERO)
                .build();

        BigDecimal total = BigDecimal.ZERO;

        for (OrderDTO.Item dtoItem : orderDTO.getItems()) {

            Product product = productRepository.findById(dtoItem.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getStock() < dtoItem.getQuantity()) {
                throw new InsufficientStockException("Insufficient stock for product: " + product.getName());
            }

            product.decreaseStock(dtoItem.getQuantity());

            OrderItem item = OrderItem.builder()
                    .product(product)
                    .quantity(dtoItem.getQuantity())
                    .price(product.getPrice())
                    .order(order)
                    .build();

            order.addOrderItem(item);
            total = total.add(item.getSubtotal());
        }

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    @Transactional
    public void cancelOrder(Integer orderId) {

        Order order = orderRepository.findOrderWithItems(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() == OrderStatus.CANCELLED) return;

        for (OrderItem item : order.getOrderItems()) {
            Product product = productRepository.findById(item.getProduct().getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
                
            product.increaseStock(item.getQuantity());
        }


        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }
}