package com.example.demo.service;

import com.example.demo.dto.CartDto;
import com.example.demo.dto.UserDto;

public interface CartService {

	public CartDto findByUser(UserDto user);
//	public CartDto create(CartDto dto);
	public CartDto create(UserDto dto);
}
