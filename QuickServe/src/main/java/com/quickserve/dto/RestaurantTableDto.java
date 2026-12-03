package com.quickserve.dto;

import com.quickserve.entity.TableStatus;

public class RestaurantTableDto {

	private Long id;
	private Integer tableNumber;
	private boolean active = true;
	private TableStatus status = TableStatus.AVAILABLE;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Integer getTableNumber() {
		return tableNumber;
	}
	public void setTableNumber(Integer tableNumber) {
		this.tableNumber = tableNumber;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	public TableStatus getStatus() {
		return status;
	}
	public void setStatus(TableStatus status) {
		this.status = status;
	}     
	
	
}
