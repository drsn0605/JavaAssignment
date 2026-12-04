package com.example.demo.dto;

import java.math.BigDecimal;

public class ProductResponseDto {

	private Long id;
    private String name;
//    private String description;
    private BigDecimal price;
//    private Integer stock;
    private String imageUrl;
//    private CategoryDto category;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
    
    
}
