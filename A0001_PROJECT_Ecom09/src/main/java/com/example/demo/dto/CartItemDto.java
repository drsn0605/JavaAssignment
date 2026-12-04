package com.example.demo.dto;

import java.math.BigDecimal;

public class CartItemDto {
	
	private Long id;
//    private CartDto cart;
//    private ProductDto product;
	private ProductResponseDto product;
    private Integer quantity;
//    private BigDecimal price;
    private BigDecimal subtotal;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
//	public CartDto getCart() {
//		return cart;
//	}
//	public void setCart(CartDto cart) {
//		this.cart = cart;
//	}
	
//	public ProductDto getProduct() {
//		return product;
//	}
//	public void setProduct(ProductDto product) {
//		this.product = product;
//	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
//	public BigDecimal getPrice() {
//		return price;
//	}
//	public void setPrice(BigDecimal price) {
//		this.price = price;
//	}
	public BigDecimal getSubtotal() {
		return subtotal;
	}
	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}
	public ProductResponseDto getProduct() {
		return product;
	}
	public void setProduct(ProductResponseDto product) {
		this.product = product;
	}
    
    
}
