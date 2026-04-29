package com.soims.SOIMS.response;

import java.math.BigDecimal;

public class OrderItemResponseDTO {

	private Long productId;
	private int quantity;
	private BigDecimal price;

	public Long getProductId() {
		return productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}
}
