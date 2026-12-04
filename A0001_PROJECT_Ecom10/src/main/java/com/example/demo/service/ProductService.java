package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProductDto;

public interface ProductService {

	public ProductDto create(ProductDto dto);
	public List<ProductDto> list();
	public ProductDto update(Long id, ProductDto dto);
	public void destroy(Long id);
	public ProductDto retrive(Long id);
	public List<ProductDto> findByCategory(Long cid);
} 
