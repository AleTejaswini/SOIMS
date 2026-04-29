package com.soims.SOIMS.request;

import com.soims.SOIMS.entity.OrderStatus;


public class OrderStatusUpdateRequestDTO {

    private OrderStatus status;

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
