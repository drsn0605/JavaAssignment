package com.quickserve.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickserve.entity.Order;

public interface OrderRepo extends JpaRepository<Order, Long>{

}
