package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CartDto;
import com.example.demo.dto.CartItemDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.dto.UserDto;
import com.example.demo.service.CartItemService;
import com.example.demo.service.CartService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/cart")
public class CartController {

	@Autowired
	CartService cartservice;
	
	@Autowired
	UserService userservice;
	
	@Autowired
	ProductService productservice;
	
	@Autowired
	CartItemService cartItemService;
	
	@PostMapping("/")
	public ResponseEntity<CartItemDto> create(@RequestBody CartItemDto dto, @RequestParam("product") Long id ){
		UserDto user = userservice.retrive(2L);
//		UserResponseDto newUser = mapper.map(user, UserResponseDto.class);
		ProductDto product = productservice.retrive(id);
//		dto.setProduct(product);
//		ProductResponseDto responseDto = mapper.ma
		
		CartDto isExist = cartservice.findByUser(user);
//		System.out.println(isExist.getId());
		if(isExist == null) {
//			CartDto cart = new CartDto();
//			cart.setUser(user);
//			cart.setUser(mapper.map(user, UserResponseDto.class));
			isExist = cartservice.create(user);
		}
		
//		System.out.println(isExist.getId());
//		System.out.println(isExist);
		
//		dto.setCart(isExist);
		CartItemDto created = cartItemService.create(isExist.getId(), dto, product);
		return new ResponseEntity<>(created, HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<CartDto> retrive() {
		UserDto user = userservice.retrive(2L);
		CartDto cart = cartservice.findByUser(user);
		return new ResponseEntity<>(cart, HttpStatus.OK);
	}
	
	@DeleteMapping("/product/{id}")
	public ResponseEntity<String> remove(@PathVariable("pid") Long pid) {
		UserDto user = userservice.retrive(2L);
		CartDto cart = cartservice.findByUser(user);
		ProductDto product = productservice.retrive(pid);
		cartItemService.remove(cart,product);
		return ResponseEntity.ok("Product removed");
	}
}
