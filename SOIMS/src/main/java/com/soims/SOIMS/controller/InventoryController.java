package com.soims.SOIMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.soims.SOIMS.request.InventoryRequestDTO;
import com.soims.SOIMS.response.InventoryResponseDTO;
import com.soims.SOIMS.service.InventoryService;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

	@Autowired
	private InventoryService inventoryService;

	@PostMapping
	public InventoryResponseDTO addInventory(@RequestBody InventoryRequestDTO dto) {
		return inventoryService.addInventory(dto);
	}

	@GetMapping("/product/{productId}")
	public InventoryResponseDTO getByProduct(@PathVariable Long productId) {
		return inventoryService.getInventoryByProduct(productId);
	}

	@GetMapping
	public List<InventoryResponseDTO> getAll() {
		return inventoryService.listAllInventory();
	}

	@PutMapping("/reduce-stock")
	public String reduceStock(@RequestParam Long productId, @RequestParam int quantity) {

		inventoryService.reduceStock(productId, quantity);
		return "Stock reduced successfully";
	}

	@PutMapping("/add-stock")
	public String addStock(@RequestParam Long productId, @RequestParam int quantity) {

		inventoryService.addStock(productId, quantity);
		return "Stock added successfully";
	}
}