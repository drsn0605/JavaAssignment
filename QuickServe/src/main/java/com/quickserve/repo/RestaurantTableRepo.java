package com.quickserve.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickserve.entity.RestaurantTable;

public interface RestaurantTableRepo extends JpaRepository<RestaurantTable, Long>{

}
