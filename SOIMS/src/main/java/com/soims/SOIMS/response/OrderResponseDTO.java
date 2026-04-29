package com.soims.SOIMS.response;

import java.math.BigDecimal;
import java.util.List;

import com.soims.SOIMS.entity.OrderStatus;

public class OrderResponseDTO {

	private Long id;
	private Long userId;
	private BigDecimal totalAmount;
	private OrderStatus status;
	private List<OrderItemResponseDTO> items;

	public Long getId() {
		return id;
	}

	public Long getUserId() {
		return userId;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public List<OrderItemResponseDTO> getItems() {
		return items;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public void setItems(List<OrderItemResponseDTO> items) {
		this.items = items;
	}
}
