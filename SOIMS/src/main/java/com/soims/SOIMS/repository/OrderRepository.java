package com.soims.SOIMS.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.soims.SOIMS.entity.Order;
import com.soims.SOIMS.entity.OrderStatus;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser_Id(Long userId);

    List<Order> findByStatus(OrderStatus status);
}
