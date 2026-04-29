package com.soims.SOIMS.mapper;

import org.mapstruct.*;
import com.soims.SOIMS.entity.*;
import com.soims.SOIMS.request.InventoryRequestDTO;
import com.soims.SOIMS.response.InventoryResponseDTO;

@Mapper(componentModel = "spring")
public interface InventoryMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lastUpdated", ignore = true)
    @Mapping(target = "product", source = "productId", qualifiedByName = "mapProduct")
    Inventory toEntity(InventoryRequestDTO dto);

    @Mapping(target = "productId", source = "product.id")
    InventoryResponseDTO toDTO(Inventory inventory);

    @Named("mapProduct")
    default Product mapProduct(Long productId) {
        if (productId == null) return null;
        Product p = new Product();
        p.setId(productId);
        return p;
    }
}