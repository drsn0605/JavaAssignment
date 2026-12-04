package com.example.demo.serviceImpl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CartDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Cart;
import com.example.demo.model.User;
import com.example.demo.repo.CartRepo;
import com.example.demo.service.CartService;

@Service
public class CartServiceImpl implements CartService{

	@Autowired
	CartRepo repo;
	
	@Autowired
	ModelMapper mapper;
	
	@Override
	public CartDto findByUser(UserDto user) {
//		CartDto dt = null;
//		Cart cart = repo.findByUser(mapper.map(user, User.class));
//		if(cart != null) {
//			dt = mapper.map(cart, CartDto.class);
//		}
//		return dt;
		
		//another concise way
		Cart cart = repo.findByUser(mapper.map(user, User.class));
		if(cart == null) {
			return null;
		}
		return mapper.map(cart, CartDto.class);
	}

	@Override
	public CartDto create(UserDto dto) {
		Cart cart = new Cart();
		cart.setUser(mapper.map(dto, User.class));
		Cart created = repo.save(cart);
		return mapper.map(created, CartDto.class);
	}

}
