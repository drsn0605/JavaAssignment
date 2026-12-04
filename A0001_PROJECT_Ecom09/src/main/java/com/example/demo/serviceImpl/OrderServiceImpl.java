package com.example.demo.serviceImpl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.OrderDto;
import com.example.demo.model.Order;
import com.example.demo.repo.OrderRepo;
import com.example.demo.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService{

	@Autowired
	OrderRepo repo;
	
	@Autowired
	ModelMapper mapper;
	
	@Override
	public OrderDto create(OrderDto dto) {
		Order created = repo.save(mapper.map(dto, Order.class));
		return mapper.map(created, OrderDto.class);
	}

}
