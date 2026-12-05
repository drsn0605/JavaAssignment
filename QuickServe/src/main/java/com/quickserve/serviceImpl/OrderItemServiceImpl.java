package com.quickserve.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.quickserve.dto.OrderItemDto;
import com.quickserve.entity.MenuItem;
import com.quickserve.entity.Order;
import com.quickserve.entity.OrderItem;
import com.quickserve.entity.OrderStatus;
import com.quickserve.payload.ResourceNotFoundException;
import com.quickserve.repo.MenuItemRepo;
import com.quickserve.repo.OrderItemRepo;
import com.quickserve.repo.OrderRepo;
import com.quickserve.service.OrderItemService;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Autowired
    private OrderItemRepo orderItemRepo;

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private MenuItemRepo menuItemRepo;

    @Autowired
    private ModelMapper mapper;

    @Override
    public OrderItemDto addOrderItem(OrderItemDto dto) {
        //loads the order 
    	Order order = orderRepo.findById(dto.getOrderId()).orElseThrow(
        		() -> new ResourceNotFoundException("Order", "id", dto.getOrderId()));      
        
    	//status check
        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Cannot add items to a cancelled order");
        }
        
        //saving the item:
        MenuItem menuItem = menuItemRepo.findById(dto.getMenuItemId()).orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", dto.getMenuItemId()));
        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(order);
        orderItem.setMenuItem(menuItem);
        orderItem.setQuantity(dto.getQuantity());
        orderItem.setUnitPrice(menuItem.getPrice());
        return toDto(orderItemRepo.save(orderItem));
    }

    @Override
    public List<OrderItemDto> getOrderItemsByOrderId(Long orderId) {
        orderRepo.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        return orderItemRepo.findByOrder_Id(orderId)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public OrderItemDto updateQuantity(Long id, Integer quantity) {
        OrderItem orderItem = orderItemRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("OrderItem", "id", id));
        orderItem.setQuantity(quantity);
        return toDto(orderItemRepo.save(orderItem));
    }

    @Override
    public void removeOrderItem(Long id) {
        OrderItem orderItem = orderItemRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("OrderItem", "id", id));
        orderItemRepo.delete(orderItem);
    }

    private OrderItemDto toDto(OrderItem orderItem) {
        OrderItemDto dto = mapper.map(orderItem, OrderItemDto.class);
        dto.setOrderId(orderItem.getOrder().getId());
        dto.setMenuItemId(orderItem.getMenuItem().getId());
        dto.setUnitPrice(orderItem.getUnitPrice());
        return dto;
    }
}