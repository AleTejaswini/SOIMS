package com.soims.SOIMS.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.soims.SOIMS.entity.Product;
import com.soims.SOIMS.exceptions.ResourceNotFoundException;
import com.soims.SOIMS.mapper.ProductMapper;
import com.soims.SOIMS.repository.ProductRepository;
import com.soims.SOIMS.request.ProductRequestDTO;
import com.soims.SOIMS.response.ProductResponseDTO;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private ProductMapper productMapper;

	public ProductResponseDTO createProduct(ProductRequestDTO dto) {

		Product product = productMapper.toEntity(dto);

		product.setCreatedAt(LocalDateTime.now());
		product.setUpdatedAt(LocalDateTime.now());

		return productMapper.toDTO(productRepository.save(product));
	}

	public Product getProductEntity(Long id) {

		return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
	}

	public ProductResponseDTO getProductById(Long id) {

		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found"));

		return productMapper.toDTO(product);
	}

	@Transactional(readOnly = true)
	public List<ProductResponseDTO> listAllProducts() {

		return productRepository.findAll().stream().map(productMapper::toDTO).collect(Collectors.toList());
	}

	public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {

		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found"));

		product.setName(dto.getName());
		product.setPrice(dto.getPrice());
		product.setUpdatedAt(LocalDateTime.now());

		return productMapper.toDTO(productRepository.save(product));
	}

	public void deleteProduct(Long id) {

		Product product = productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found"));

		productRepository.delete(product);
	}
}
