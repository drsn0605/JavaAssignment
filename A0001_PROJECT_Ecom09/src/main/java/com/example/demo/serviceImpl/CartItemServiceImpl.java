package com.example.demo.serviceImpl;

import java.math.BigDecimal;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CartDto;
import com.example.demo.dto.CartItemDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.model.Cart;
import com.example.demo.model.CartItem;
import com.example.demo.model.Product;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repo.CartItemRepo;
import com.example.demo.repo.CartRepo;
import com.example.demo.service.CartItemService;

@Service
public class CartItemServiceImpl implements CartItemService{

	@Autowired
	CartItemRepo repo;
	
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	CartRepo cartrepo;
	
//	@Override
//	public CartItemDto create(,CartItemDto dto) {
//		System.out.println(dto.getCart());
//		CartItem created = repo.save(mapper.map(dto, CartItem.class));
//		return mapper.map(created,CartItemDto.class);
//	}

	@Override
	public void remove(CartDto cart, ProductDto product) {
		CartItem item = repo.findByCartAndProduct(mapper.map(cart, Cart.class), mapper.map(product, Product.class)).orElseThrow();
		repo.delete(item);
	}

	@Override
	public CartItemDto create(Long cartId, CartItemDto dto, ProductDto product) {
		Cart cart = cartrepo.findById(cartId).orElseThrow(()-> new ResourceNotFoundException("Cart","ID", cartId));
		CartItem item = mapper.map(dto, CartItem.class);
		item.setCart(cart);
		item.setProduct(mapper.map(product, Product.class));
		
		item.setPrice(product.getPrice());
		item.setSubtotal(product.getPrice().multiply(BigDecimal.valueOf(dto.getQuantity())));
		
		CartItem created = repo.save(item);
//		CartItem created = repo.save(mapper.map(dto, CartItem.class));
		return mapper.map(created, CartItemDto.class);
	}

}
