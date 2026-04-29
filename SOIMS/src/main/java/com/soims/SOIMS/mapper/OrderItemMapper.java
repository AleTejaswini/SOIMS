package com.soims.SOIMS.mapper;

import org.mapstruct.*;
import com.soims.SOIMS.entity.*;
import com.soims.SOIMS.request.OrderItemRequestDTO;
import com.soims.SOIMS.response.OrderItemResponseDTO;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "price", ignore = true)
    @Mapping(target = "order", ignore = true)
    @Mapping(target = "product", source = "productId", qualifiedByName = "mapProduct")
    OrderItem toEntity(OrderItemRequestDTO dto);

    @Mapping(target = "productId", source = "product.id")
    OrderItemResponseDTO toDTO(OrderItem item);

    @Named("mapProduct")
    default Product mapProduct(Long productId) {
        if (productId == null) return null;
        Product p = new Product();
        p.setId(productId);
        return p;
    }
}