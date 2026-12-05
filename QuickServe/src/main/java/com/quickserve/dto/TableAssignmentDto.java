package com.quickserve.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TableAssignmentDto {

	private Long id;
    @NotNull(message = "Waiter ID is required")
    @Positive(message = "Waiter ID must be positive")
    private Long waiterId;
    @NotNull(message = "Restaurant table ID is required")
    @Positive(message = "Restaurant table ID must be positive")
    private Long restaurantTableId;
    
    //Why are we using waiterId and tableId instead of objects(in entity we user Waiter waiter- which is object) ?
    //This keeps API requests and responses simple and avoids exposing nested entity objects.
    
    private LocalDateTime assignedAt;
    private boolean active = true;
    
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
	public LocalDateTime getAssignedAt() {
		return assignedAt;
	}
	public void setAssignedAt(LocalDateTime assignedAt) {
		this.assignedAt = assignedAt;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	} 
    
    
}
