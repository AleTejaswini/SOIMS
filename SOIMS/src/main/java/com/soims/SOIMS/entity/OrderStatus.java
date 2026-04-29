package com.soims.SOIMS.entity;

public enum OrderStatus {

	CREATED,

	CONFIRMED,

	SHIPPED,

	DELIVERED,

	CANCELLED;

	public boolean canTransitionTo(OrderStatus next) {
		if (next == null || next == this) {
			return false;
		}
		return switch (this) {

		case CREATED -> next == CONFIRMED || next == SHIPPED || next == CANCELLED;
		case CONFIRMED -> next == SHIPPED || next == CANCELLED;
		case SHIPPED -> next == DELIVERED;
		case DELIVERED, CANCELLED -> false;
		};
	}
}
