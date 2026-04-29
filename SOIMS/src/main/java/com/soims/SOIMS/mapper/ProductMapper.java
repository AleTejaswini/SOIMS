package com.soims.SOIMS.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.soims.SOIMS.entity.Product;
import com.soims.SOIMS.request.ProductRequestDTO;
import com.soims.SOIMS.response.ProductResponseDTO;

@Mapper(componentModel = "spring")
public interface ProductMapper {

   
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "inventory", ignore = true)
    Product toEntity(ProductRequestDTO dto);

   
    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "price", target = "price")
    @Mapping(source = "createdAt", target = "createdAt")
    @Mapping(source = "updatedAt", target = "updatedAt")
    ProductResponseDTO toDTO(Product product);
}