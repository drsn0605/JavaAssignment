package com.example.demo.serviceImpl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.dto.CartDto;
import com.example.demo.model.Cart;
import com.example.demo.model.User;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repo.CartRepo;
import com.example.demo.service.CartService;

@Service
public class CartServiceImpl implements CartService{

	@Autowired
	CartRepo repo;
	
	@Autowired
	ModelMapper mapper;
	
	@Override
	public CartDto cartByUser(User user) {
//		Cart cart = repo.findByUser(user);
//		return mapper.map(cart, CartDto.class);    "agar cart nahi mila to pura program error throw karega so,..."
		CartDto dt = null;
		Cart cart = repo.findByUser(user);
		if(cart != null) {
			dt = mapper.map(cart, CartDto.class);
		}
		return dt;
	}

	@Override
	public CartDto create(CartDto dto) {
		Cart cart = repo.save(mapper.map(dto, Cart.class));
		return mapper.map(cart, CartDto.class);
	}

	@Override
	public void destroy(Long id) {
		Cart cart = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cart", "ID", id));
		repo.delete(cart);
	}

	
}
