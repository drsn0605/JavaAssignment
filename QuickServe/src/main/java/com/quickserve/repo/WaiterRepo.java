package com.quickserve.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickserve.entity.Waiter;

public interface WaiterRepo extends JpaRepository<Waiter, Long>{

}
