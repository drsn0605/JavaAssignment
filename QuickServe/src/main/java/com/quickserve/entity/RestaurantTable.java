package com.quickserve.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="restaurant_table")
public class RestaurantTable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;                 //Unique database ID
	
	@NotNull(message = "Table number is required")
	@Min(value = 1, message = "Table number must be at least 1")
	@Max(value = 50, message = "Table number must be at most 50")
	@Column(name="table_number", unique = true, nullable = false)
	private Integer tableNumber;     //	Table number (1–50)
	
	private boolean active = true;     //	Whether the restaurant uses this table
	
	@NotNull(message = "Table status is required")
	private TableStatus status = TableStatus.AVAILABLE;     //	Current table availability
	
	public RestaurantTable() {
		
	}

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

	public TableStatus getStatus() {
		return status;
	}

	public void setStatus(TableStatus status) {
		this.status = status;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
	
	
}
