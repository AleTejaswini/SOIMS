package com.soims.SOIMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.soims.SOIMS.request.ProductRequestDTO;
import com.soims.SOIMS.response.ProductResponseDTO;
import com.soims.SOIMS.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	private ProductService productService;

	@PostMapping
	public ProductResponseDTO createProduct(@RequestBody ProductRequestDTO dto) {
		return productService.createProduct(dto);
	}

	@GetMapping
	public List<ProductResponseDTO> getAllProducts() {
		return productService.listAllProducts();
	}

	@GetMapping("/{id}")
	public ProductResponseDTO getProductById(@PathVariable Long id) {
		return productService.getProductById(id);
	}

	@DeleteMapping("/{id}")
	public String deleteProduct(@PathVariable Long id) {
		productService.deleteProduct(id);
		return "Product deleted successfully";
	}

	@PutMapping("/{id}")
	public ProductResponseDTO updateProduct(@PathVariable Long id, @RequestBody ProductRequestDTO dto) {
		return productService.updateProduct(id, dto);
	}
}