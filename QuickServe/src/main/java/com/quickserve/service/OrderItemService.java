package com.quickserve.service;

import java.util.List;

import com.quickserve.dto.OrderItemDto;

public interface OrderItemService {

    OrderItemDto addOrderItem(OrderItemDto dto);
    List<OrderItemDto> getOrderItemsByOrderId(Long orderId);
    OrderItemDto updateQuantity(Long id, Integer quantity);
    void removeOrderItem(Long id);
}