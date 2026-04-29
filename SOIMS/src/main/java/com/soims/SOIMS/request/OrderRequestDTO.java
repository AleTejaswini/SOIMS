package com.soims.SOIMS.request;

import java.util.List;

public class OrderRequestDTO {

    private Long userId;
    private List<OrderItemRequestDTO> items;

    

    public Long getUserId() {
        return userId;
    }

    public List<OrderItemRequestDTO> getItems() {
        return items;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setItems(List<OrderItemRequestDTO> items) {
        this.items = items;
    }
}