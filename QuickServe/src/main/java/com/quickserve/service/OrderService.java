package com.quickserve.service;

import java.util.List;

import com.quickserve.dto.OrderDto;
import com.quickserve.entity.OrderStatus;

public interface OrderService {

    OrderDto createOrder(OrderDto dto);
    OrderDto getOrderById(Long id);
    List<OrderDto> getAllOrders();
    OrderDto updateOrderStatus(Long id, OrderStatus status);
}