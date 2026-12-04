package com.example.demo.controller;

import java.util.List;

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

import com.example.demo.dto.AddressDto;
import com.example.demo.dto.CartDto;
import com.example.demo.dto.CartItemDtoViews;
import com.example.demo.dto.OrderDto;
import com.example.demo.dto.OrderItemDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.service.AddressService;
import com.example.demo.service.CartItemService;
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
	ModelMapper mapper;
	
	@Autowired
	OrderService orderservice;
	
	@Autowired
	CartService cartservice;
	
	@Autowired
	CartItemService cartItemservice;
	
	@PostMapping("/")
	public void create(@RequestBody OrderDto dto, @RequestParam("address") Long id ) {
		UserDto user = userservice.retrive(1l);
		dto.setUser(user);
		AddressDto address = addservice.retrive(id);
		dto.setAddress(address);
		
		OrderDto created = orderservice.create(dto);
		CartDto cart = cartservice.findByUser(mapper.map(user, User.class));
		OrderItemDto odto = new OrderItemDto();
		for(CartItemDtoViews cartItem : cart.getItems()) {
			odto.setOrder(created);
			odto.setProduct(cartItem.getProduct());
			odto.setQty(cartItem.getQty());
			odto.setPrice(cartItem.getProduct().getPrice());
			
			orderservice.create(odto);
			cartItemservice.destroy(cartItem.getId());
		}
		cartservice.destroy(cart.getId());
	}
	
	@GetMapping("/")
	public ResponseEntity<List<OrderDto>> list() {
		UserDto user = userservice.retrive(1l);
		List<OrderDto> dtos = orderservice.list(user);
		return new ResponseEntity<>(dtos , HttpStatus.OK);
	}
	
	@GetMapping()
	public ResponseEntity<List<OrderDto>> listAll() {
		List<OrderDto> dtos = orderservice.listAll();
		return new ResponseEntity<>(dtos , HttpStatus.OK);
	}
}
