package com.soims.SOIMS.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.soims.SOIMS.entity.Order;
import com.soims.SOIMS.entity.Payment;
import com.soims.SOIMS.entity.PaymentStatus;
import com.soims.SOIMS.exceptions.BadRequestException;
import com.soims.SOIMS.exceptions.ResourceNotFoundException;
import com.soims.SOIMS.mapper.PaymentMapper;
import com.soims.SOIMS.repository.OrderRepository;
import com.soims.SOIMS.repository.PaymentRepository;
import com.soims.SOIMS.request.PaymentRequestDTO;
import com.soims.SOIMS.response.PaymentResponseDTO;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private PaymentMapper paymentMapper;

    @Transactional
    public PaymentResponseDTO initiatePayment(PaymentRequestDTO dto) {

        if (dto.getOrderId() == null) {
            throw new BadRequestException("orderId is required");
        }
        if (dto.getPaymentMethod() == null) {
            throw new BadRequestException("paymentMethod is required");
        }

        Order order = orderRepository.findById(dto.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        paymentRepository.findByOrder_Id(order.getId()).ifPresent(existing -> {
            throw new BadRequestException("Payment already exists for order " + order.getId());
        });

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setStatus(PaymentStatus.PENDING);

        Payment saved = paymentRepository.save(payment);
        return paymentMapper.toDTO(saved);
    }

    @Transactional
    public PaymentResponseDTO updatePaymentStatus(Long paymentId, PaymentStatus newStatus) {

        if (newStatus == null) {
            throw new BadRequestException("status is required");
        }

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

        PaymentStatus current = payment.getStatus();
        if (!current.canTransitionTo(newStatus)) {
            throw new BadRequestException("Cannot change payment status from " + current + " to " + newStatus);
        }

        payment.setStatus(newStatus);

        if (newStatus == PaymentStatus.SUCCESS) {
            payment.setTransactionId(UUID.randomUUID().toString());
            payment.setPaidAt(LocalDateTime.now());
        }

        return paymentMapper.toDTO(paymentRepository.save(payment));
    }

    @Transactional(readOnly = true)
    public PaymentResponseDTO getPaymentByOrder(Long orderId) {
        Payment payment = paymentRepository.findByOrder_Id(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found for order " + orderId));
        return paymentMapper.toDTO(payment);
    }

    @Transactional(readOnly = true)
    public PaymentResponseDTO getPaymentById(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));
        return paymentMapper.toDTO(payment);
    }

    @Transactional(readOnly = true)
    public List<PaymentResponseDTO> listPayments(PaymentStatus status) {
        List<Payment> payments = (status == null)
                ? paymentRepository.findAll()
                : paymentRepository.findByStatus(status);
        return payments.stream().map(paymentMapper::toDTO).collect(Collectors.toList());
    }
}
