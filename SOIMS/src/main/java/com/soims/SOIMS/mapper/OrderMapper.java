package com.soims.SOIMS.mapper;

import org.mapstruct.*;
import com.soims.SOIMS.entity.*;
import com.soims.SOIMS.request.OrderRequestDTO;
import com.soims.SOIMS.response.OrderResponseDTO;

@Mapper(componentModel = "spring", uses = {OrderItemMapper.class})
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "user", source = "userId", qualifiedByName = "mapUser")
    @Mapping(target = "orderItems", source = "items")
    Order toEntity(OrderRequestDTO dto);

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "items", source = "orderItems")
    OrderResponseDTO toDTO(Order order);

    @Named("mapUser")
    default User mapUser(Long userId) {
        if (userId == null) return null;
        User u = new User();
        u.setId(userId);
        return u;
    }
}