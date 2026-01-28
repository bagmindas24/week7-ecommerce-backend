package com.ecommerce.service;

import com.ecommerce.model.entity.Order;
import com.ecommerce.model.entity.Payment;
import com.ecommerce.model.enums.OrderStatus;
import com.ecommerce.model.enums.PaymentStatus;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public Payment createPayment(Order order) {

        Payment payment = Payment.builder()
                .order(order)
                .amount(order.getTotalAmount())
                .method("COD")
                .status(PaymentStatus.INITIATED)
                .transactionId(UUID.randomUUID().toString())
                .build();

        return paymentRepository.save(payment);
    }

    public void markPaymentSuccess(Payment payment) {
        payment.setStatus(PaymentStatus.SUCCESS);

        // Update order status when payment succeeds
        Order order = payment.getOrder();
        order.setStatus(OrderStatus.CONFIRMED);

        paymentRepository.save(payment);
    }

    public void markPaymentFailed(Payment payment) {
        payment.setStatus(PaymentStatus.FAILED);
        paymentRepository.save(payment);
    }
}