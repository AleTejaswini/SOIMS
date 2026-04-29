package com.soims.SOIMS.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.soims.SOIMS.entity.Order;
import com.soims.SOIMS.entity.OrderItem;
import com.soims.SOIMS.entity.OrderStatus;
import com.soims.SOIMS.entity.Product;
import com.soims.SOIMS.entity.User;
import com.soims.SOIMS.exceptions.BadRequestException;
import com.soims.SOIMS.exceptions.ForbiddenException;
import com.soims.SOIMS.exceptions.ResourceNotFoundException;
import com.soims.SOIMS.mapper.OrderMapper;
import com.soims.SOIMS.repository.OrderRepository;
import com.soims.SOIMS.repository.ProductRepository;
import com.soims.SOIMS.repository.UserRepository;
import com.soims.SOIMS.request.OrderItemRequestDTO;
import com.soims.SOIMS.request.OrderRequestDTO;
import com.soims.SOIMS.response.OrderResponseDTO;

@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserService userService;

	@Autowired
	private InventoryService inventoryService;

	@Autowired
	private OrderMapper orderMapper;

	@Transactional
	public OrderResponseDTO placeOrder(OrderRequestDTO dto) {

		User user = userService.getUserEntity(dto.getUserId());

		Order order = new Order();
		order.setUser(user);
		order.setStatus(OrderStatus.CREATED);
		order.setCreatedAt(LocalDateTime.now());

		List<OrderItem> items = new ArrayList<>();
		BigDecimal total = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

		for (OrderItemRequestDTO itemDTO : dto.getItems()) {

			Product product = productRepository.findById(itemDTO.getProductId())
					.orElseThrow(() -> new ResourceNotFoundException("Product not found"));

			inventoryService.reduceStock(product.getId(), itemDTO.getQuantity());

			OrderItem item = new OrderItem();
			item.setProduct(product);
			item.setQuantity(itemDTO.getQuantity());
			item.setPrice(product.getPrice());
			item.setOrder(order);

			BigDecimal lineTotal = product.getPrice().multiply(BigDecimal.valueOf(itemDTO.getQuantity())).setScale(2,
					RoundingMode.HALF_UP);
			total = total.add(lineTotal);
			items.add(item);
		}

		order.setOrderItems(items);
		order.setTotalAmount(total);

		Order saved = orderRepository.save(order);

		return orderMapper.toDTO(saved);
	}

	@Transactional
	public OrderResponseDTO updateOrderStatus(Long orderId, OrderStatus newStatus) {
		if (newStatus == null) {
			throw new BadRequestException("status is required");
		}

		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new ResourceNotFoundException("Order not found"));

		OrderStatus current = order.getStatus();
		if (!current.canTransitionTo(newStatus)) {
			throw new BadRequestException("Cannot change status from " + current + " to " + newStatus);
		}

		order.setStatus(newStatus);
		return orderMapper.toDTO(orderRepository.save(order));
	}

	@Transactional(readOnly = true)
	public OrderResponseDTO getOrderForCaller(Long orderId, String username) {
		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new ResourceNotFoundException("Order not found"));

		User caller = userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));

		String roleName = caller.getRole().getName();
		boolean staff = "ADMIN".equals(roleName) || "MANAGER".equals(roleName);
		if (!staff && !order.getUser().getId().equals(caller.getId())) {
			throw new ForbiddenException("You can only view your own orders");
		}

		return orderMapper.toDTO(order);
	}

	@Transactional(readOnly = true)
	public List<OrderResponseDTO> listOrdersForStaff(OrderStatus status) {
		List<Order> orders = status == null ? orderRepository.findAll() : orderRepository.findByStatus(status);
		return orders.stream().map(orderMapper::toDTO).collect(Collectors.toList());
	}

	public List<OrderResponseDTO> getOrdersByUser(Long userId) {

		List<Order> orders = orderRepository.findByUser_Id(userId);

		List<OrderResponseDTO> response = new ArrayList<>();
		for (Order o : orders) {
			response.add(orderMapper.toDTO(o));
		}
		return response;
	}
}
