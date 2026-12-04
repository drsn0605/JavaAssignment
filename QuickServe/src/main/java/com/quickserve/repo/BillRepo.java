package com.quickserve.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickserve.entity.Bill;

public interface BillRepo extends JpaRepository<Bill, Long>{

//	Bill findByOrder_Id(Long orderId);
	
	Optional<Bill> findByOrder_Id(Long orderId);
}
