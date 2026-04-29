package com.soims.SOIMS.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.soims.SOIMS.entity.Inventory;
import com.soims.SOIMS.entity.Product;
import com.soims.SOIMS.exceptions.InsufficientStockException;
import com.soims.SOIMS.exceptions.ResourceNotFoundException;
import com.soims.SOIMS.mapper.InventoryMapper;
import com.soims.SOIMS.repository.InventoryRepository;
import com.soims.SOIMS.repository.ProductRepository;
import com.soims.SOIMS.request.InventoryRequestDTO;
import com.soims.SOIMS.response.InventoryResponseDTO;

@Service
public class InventoryService {

	@Autowired
	private InventoryRepository inventoryRepository;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private InventoryMapper inventoryMapper;

	public InventoryResponseDTO addInventory(InventoryRequestDTO dto) {

		Product product = productRepository.findById(dto.getProductId())
				.orElseThrow(() -> new ResourceNotFoundException("Product not found"));

		Inventory inventory = inventoryMapper.toEntity(dto);
		inventory.setProduct(product);
		inventory.setLastUpdated(LocalDateTime.now());

		return inventoryMapper.toDTO(inventoryRepository.save(inventory));
	}

	public InventoryResponseDTO getInventoryByProduct(Long productId) {

		Inventory inventory = inventoryRepository.findByProduct_Id(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));

		return inventoryMapper.toDTO(inventory);
	}

	@Transactional(readOnly = true)
	public List<InventoryResponseDTO> listAllInventory() {

		return inventoryRepository.findAll().stream().map(inventoryMapper::toDTO).collect(Collectors.toList());
	}

	public void reduceStock(Long productId, int qty) {

		Inventory inventory = inventoryRepository.findByProduct_Id(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));

		if (inventory.getQuantity() < qty) {
			throw new InsufficientStockException("Not enough stock available");
		}

		inventory.setQuantity(inventory.getQuantity() - qty);
		inventory.setLastUpdated(LocalDateTime.now());

		inventoryRepository.save(inventory);
	}

	public void addStock(Long productId, int qty) {

		Inventory inventory = inventoryRepository.findByProduct_Id(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));

		inventory.setQuantity(inventory.getQuantity() + qty);
		inventory.setLastUpdated(LocalDateTime.now());

		inventoryRepository.save(inventory);
	}
}