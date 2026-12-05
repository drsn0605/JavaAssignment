package com.quickserve.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "table_assignments")
public class TableAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Waiter is required")
    @ManyToOne   //ManyToOne with waiter - One waiter can have multiple table assignments.
    @JoinColumn(name = "waiter_id", nullable = false)
    private Waiter waiter;

    @NotNull(message = "Restaurant table is required")
    @ManyToOne   		//@ManyToOne with RestaurantTable
    					//One restaurant table can have multiple assignment records over time,
    					//but ideally only one active assignment at a time.
    @JoinColumn(name = "table_id", nullable = false)
    private RestaurantTable restaurantTable;

    @NotNull(message = "Assignment time is required")
    private LocalDateTime assignedAt;

    private boolean active = true;      //true = Assignment is currently active, false = Assignment has ended.

    public TableAssignment() {
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Waiter getWaiter() {
		return waiter;
	}

	public void setWaiter(Waiter waiter) {
		this.waiter = waiter;
	}

	public RestaurantTable getRestaurantTable() {
		return restaurantTable;
	}

	public void setRestaurantTable(RestaurantTable restaurantTable) {
		this.restaurantTable = restaurantTable;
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
