package com.soims.SOIMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.soims.SOIMS.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}