package com.soims.SOIMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.soims.SOIMS.entity.OrderStatus;
import com.soims.SOIMS.request.OrderRequestDTO;
import com.soims.SOIMS.request.OrderStatusUpdateRequestDTO;
import com.soims.SOIMS.response.OrderResponseDTO;
import com.soims.SOIMS.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	@Autowired
	private OrderService orderService;

	@PostMapping
	public OrderResponseDTO placeOrder(@RequestBody OrderRequestDTO dto) {
		return orderService.placeOrder(dto);
	}

	@GetMapping("/user/{userId}")
	public List<OrderResponseDTO> getOrdersByUser(@PathVariable Long userId) {
		return orderService.getOrdersByUser(userId);
	}

	@GetMapping
	public List<OrderResponseDTO> listOrders(@RequestParam(required = false) OrderStatus status) {
		return orderService.listOrdersForStaff(status);
	}

	@GetMapping("/{orderId}")
	public OrderResponseDTO getOrder(@PathVariable Long orderId, Authentication authentication) {
		return orderService.getOrderForCaller(orderId, authentication.getName());
	}

	@PatchMapping("/{orderId}/status")
	public OrderResponseDTO updateStatus(@PathVariable Long orderId, @RequestBody OrderStatusUpdateRequestDTO body) {
		return orderService.updateOrderStatus(orderId, body.getStatus());
	}
}
