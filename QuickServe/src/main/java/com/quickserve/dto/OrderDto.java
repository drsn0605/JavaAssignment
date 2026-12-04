package com.quickserve.dto;

import java.time.LocalDateTime;

import com.quickserve.entity.OrderStatus;

public class OrderDto {

	private Long id;
    private Long waiterId;
    private Long restaurantTableId;
    private LocalDateTime createdAt;
    private OrderStatus status = OrderStatus.PENDING;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getWaiterId() {
		return waiterId;
	}
	public void setWaiterId(Long waiterId) {
		this.waiterId = waiterId;
	}
	public Long getRestaurantTableId() {
		return restaurantTableId;
	}
	public void setRestaurantTableId(Long restaurantTableId) {
		this.restaurantTableId = restaurantTableId;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public OrderStatus getStatus() {
		return status;
	}
	public void setStatus(OrderStatus status) {
		this.status = status;
	}
    
    

}
