package com.quickserve.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.quickserve.dto.OrderDto;
import com.quickserve.entity.Order;
import com.quickserve.entity.OrderStatus;
import com.quickserve.entity.RestaurantTable;
import com.quickserve.entity.Waiter;
import com.quickserve.payload.ResourceNotFoundException;
import com.quickserve.repo.OrderRepo;
import com.quickserve.repo.RestaurantTableRepo;
import com.quickserve.repo.WaiterRepo;
import com.quickserve.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private WaiterRepo waiterRepo;

    @Autowired
    private RestaurantTableRepo restaurantTableRepo;

    @Autowired
    ModelMapper mapper;
    
    @Override
    public OrderDto createOrder(OrderDto dto) {
        Waiter waiter = waiterRepo.findById(dto.getWaiterId()).orElseThrow(() -> new ResourceNotFoundException("Waiter", "id", dto.getWaiterId()));
        RestaurantTable table = restaurantTableRepo.findById(dto.getRestaurantTableId()).orElseThrow(() -> new ResourceNotFoundException("RestaurantTable", "id", dto.getRestaurantTableId()));
        Order order = new Order();
        order.setWaiter(waiter);
        order.setRestaurantTable(table);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        return toDto(orderRepo.save(order));
    }

    @Override
    public OrderDto getOrderById(Long id) {
        Order order = orderRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
//        return toDto(order);
        
        //explicit mapping (not recommended)
        OrderDto dto = mapper.map(order, OrderDto.class);  
        dto.setWaiterId(order.getWaiter().getId());
        dto.setRestaurantTableId(order.getRestaurantTable().getId());
        return dto;
    }

    @Override
    public List<OrderDto> getAllOrders() {
//        return orderRepo.findAll()
//                .stream()
//                .map(this::toDto)
//                .collect(Collectors.toList());
    	List<Order> olist = orderRepo.findAll();
    	List<OrderDto> dtos = olist.stream().map(o->{
    		OrderDto dto = mapper.map(o, OrderDto.class);
            dto.setWaiterId(o.getWaiter().getId());       //explicit mapping 
            dto.setRestaurantTableId(o.getRestaurantTable().getId());       //explicit mapping 
    		return dto;
    	}).collect(Collectors.toList());
    	return dtos;
    }

    @Override
    public OrderDto updateOrderStatus(Long id, OrderStatus status) {
        Order order = orderRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
        
//      This code protects the order’s status from invalid cancellation changes:
//      - If the order is already CANCELLED, it rejects any further status change with 409 Conflict. A cancelled order stays cancelled.
//      - If someone tries to cancel an order that is not PENDING—for example, it’s PREPARING—it rejects the cancellation with 409 Conflict. 
//      Under this rule, only pending orders can be cancelled.
//      order.getStatus() is the order’s current status. status is the new status requested by the API.

        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A cancelled order cannot be changed");
        }

        if (status == OrderStatus.CANCELLED
                && order.getStatus() != OrderStatus.PENDING) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Only pending orders can be cancelled");
        }
             
        order.setStatus(status);
        return toDto(orderRepo.save(order));
    }

    //recommended (implicit mapping with the using of toDto method. 
    private OrderDto toDto(Order order) {   
        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setWaiterId(order.getWaiter().getId());
        dto.setRestaurantTableId(order.getRestaurantTable().getId());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setStatus(order.getStatus());
        return dto;
    }
}