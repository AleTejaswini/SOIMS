package com.soims.SOIMS.response;

public class InventoryResponseDTO {

	private Long id;
	private Long productId;
	private int quantity;

	public Long getId() {
		return id;
	}

	public Long getProductId() {
		return productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
}