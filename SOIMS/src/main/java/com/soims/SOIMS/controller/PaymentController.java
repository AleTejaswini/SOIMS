package com.soims.SOIMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.soims.SOIMS.entity.PaymentStatus;
import com.soims.SOIMS.request.PaymentRequestDTO;
import com.soims.SOIMS.request.PaymentStatusUpdateRequestDTO;
import com.soims.SOIMS.response.PaymentResponseDTO;
import com.soims.SOIMS.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public PaymentResponseDTO initiatePayment(@RequestBody PaymentRequestDTO dto) {
        return paymentService.initiatePayment(dto);
    }

    @GetMapping("/{paymentId}")
    public PaymentResponseDTO getPayment(@PathVariable Long paymentId) {
        return paymentService.getPaymentById(paymentId);
    }

    @GetMapping("/order/{orderId}")
    public PaymentResponseDTO getPaymentByOrder(@PathVariable Long orderId) {
        return paymentService.getPaymentByOrder(orderId);
    }

    @GetMapping
    public List<PaymentResponseDTO> listPayments(@RequestParam(required = false) PaymentStatus status) {
        return paymentService.listPayments(status);
    }

    @PatchMapping("/{paymentId}/status")
    public PaymentResponseDTO updateStatus(@PathVariable Long paymentId,
                                           @RequestBody PaymentStatusUpdateRequestDTO body) {
        return paymentService.updatePaymentStatus(paymentId, body.getStatus());
    }
}
