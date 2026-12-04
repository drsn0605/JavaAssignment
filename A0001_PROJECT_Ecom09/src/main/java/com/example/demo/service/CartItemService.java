package com.example.demo.service;

import com.example.demo.dto.CartDto;
import com.example.demo.dto.CartItemDto;
import com.example.demo.dto.ProductDto;

public interface CartItemService {

	public CartItemDto create(Long cartId, CartItemDto dto, ProductDto product);
	public void remove(CartDto cart,ProductDto product);
}
