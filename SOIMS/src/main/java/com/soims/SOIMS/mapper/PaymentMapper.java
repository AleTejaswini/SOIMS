package com.soims.SOIMS.mapper;

import org.mapstruct.*;

import com.soims.SOIMS.entity.Order;
import com.soims.SOIMS.entity.Payment;
import com.soims.SOIMS.request.PaymentRequestDTO;
import com.soims.SOIMS.response.PaymentResponseDTO;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "transactionId", ignore = true)
    @Mapping(target = "paidAt", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "amount", ignore = true)
    @Mapping(target = "order", source = "orderId", qualifiedByName = "mapOrder")
    Payment toEntity(PaymentRequestDTO dto);

    @Mapping(target = "orderId", source = "order.id")
    PaymentResponseDTO toDTO(Payment payment);

    @Named("mapOrder")
    default Order mapOrder(Long orderId) {
        if (orderId == null) return null;
        Order o = new Order();
        o.setId(orderId);
        return o;
    }
}
