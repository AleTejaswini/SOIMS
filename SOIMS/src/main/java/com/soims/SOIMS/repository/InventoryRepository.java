package com.soims.SOIMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.soims.SOIMS.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    Optional<Inventory> findByProduct_Id(Long productId);
}
