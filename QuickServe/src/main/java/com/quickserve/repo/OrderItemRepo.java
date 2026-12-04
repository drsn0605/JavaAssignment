package com.quickserve.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickserve.entity.OrderItem;

public interface OrderItemRepo extends JpaRepository<OrderItem, Long>{

	List<OrderItem> findByOrder_Id(Long orderId);
}
