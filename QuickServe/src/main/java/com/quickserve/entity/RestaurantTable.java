package com.quickserve.entity;

import jakarta.persistence.*;

@Entity
@Table(name="restaurant_table")
public class RestaurantTable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;                 //Unique database ID
	
	@Column(name="table_number", unique = true, nullable = false)
	private Integer tableNumber;     //	Table number (1–50)
	
	private boolean active = true;     //	Whether the restaurant uses this table
	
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
