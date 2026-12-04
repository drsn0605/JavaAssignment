package com.example.demo.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CartDto {
	
	private Long id;
    private UserResponseDto user;
    private List<CartItemDto> cartItems = new ArrayList<>();
    private BigDecimal totalAmount = BigDecimal.ZERO;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
//	public UserDto getUser() {
//		return user;
//	}
//	public void setUser(UserDto user) {
//		this.user = user;
//	}
	public List<CartItemDto> getCartItems() {
		return cartItems;
	}
	public void setCartItems(List<CartItemDto> cartItems) {
		this.cartItems = cartItems;
	}
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
	public UserResponseDto getUser() {
		return user;
	}
	public void setUser(UserResponseDto user) {
		this.user = user;
	}
    
    
}
