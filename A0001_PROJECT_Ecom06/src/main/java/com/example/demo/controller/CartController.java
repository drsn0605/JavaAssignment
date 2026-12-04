package com.example.demo.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CartDto;
import com.example.demo.dto.CartItemDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.service.CartItemService;
import com.example.demo.service.CartService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/cart")
public class CartController {

	@Autowired
	ProductService proservice;
	
	@Autowired
	UserService userservice;
	
	@Autowired
	CartService cartservice;
	
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	CartItemService cartItemservice;
	
	@PostMapping("/")
	public ResponseEntity<CartItemDto> create(@RequestBody CartItemDto dto, @RequestParam("product") Long id) {
		UserDto user = userservice.retrive(1l);
		ProductDto product = proservice.retrive(id);
		dto.setProduct(product);
		
		CartDto isExist = cartservice.cartByUser(mapper.map(user, User.class));
		if(isExist == null) {
			CartDto cart = new CartDto();
			cart.setUser(user);
			isExist = cartservice.create(cart);
		}
		dto.setCart(isExist);
		
		CartItemDto created = cartItemservice.create(dto);
		return new ResponseEntity<>(created, HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<CartDto> view() {
		UserDto user = userservice.retrive(1l);
		CartDto cart = cartservice.cartByUser(mapper.map(user, User.class));
		return new ResponseEntity<>(cart, HttpStatus.OK);
	}
}
