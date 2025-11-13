package com.example.signin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.signin.model.Product;
import com.example.signin.repository.ProductRepository;

@Service
public class ProductService {
	
	private final ProductRepository productRepository;
	
	public ProductService (ProductRepository repository) {
		this.productRepository = repository;
	}
	
	public List<Product> getAll () {
		return this.productRepository.findAll();
	}
	
	public Optional<Product> getById(Long id) {
		return this.productRepository.findById(id);
	}
	
	public Product saveProduct(Product product) {
		return this.productRepository.save(product);
	}
	
	public void deleteProduct(Long id) {
		this.productRepository.deleteById(id);
	}
}
