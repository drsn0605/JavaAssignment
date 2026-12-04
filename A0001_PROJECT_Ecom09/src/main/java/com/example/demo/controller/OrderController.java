package com.example.demo.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AddressDto;
import com.example.demo.dto.CartDto;
import com.example.demo.dto.OrderDto;
import com.example.demo.dto.OrderItemDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Cart;
import com.example.demo.model.User;
import com.example.demo.service.AddressService;
import com.example.demo.service.CartService;
import com.example.demo.service.OrderService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	UserService userservice;
	
	@Autowired
	AddressService addservice;
	
	@Autowired
	OrderService orderservice;
	
	@Autowired
	CartService cartservice;
	
	@Autowired
	ModelMapper mapper;
	
	@PostMapping("/")
	public void create(@RequestBody OrderDto dto, @RequestParam("address") Long aid) {
		UserDto user = userservice.retrive(1L);
		AddressDto address = addservice.retrive(aid);
		dto.setUser(user);
		dto.setAddress(address);
		
		OrderDto created = orderservice.create(dto);
		CartDto cart = cartservice.findByUser(user);
		
		OrderItemDto odto = new OrderItemDto();
//		for(CartItemDto cartItem : cart.getCartItems()) {
//			
//		}
	}
}
