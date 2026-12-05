package com.quickserve.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.quickserve.dto.OrderItemDto;
import com.quickserve.service.OrderItemService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

@RestController
@RequestMapping("/api/order-items")
@Validated
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    @PostMapping
    public ResponseEntity<OrderItemDto> addOrderItem( 
    		@Valid @RequestBody OrderItemDto dto) {
        OrderItemDto created = orderItemService.addOrderItem(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderItemDto>> getOrderItemsByOrderId(
    		@PathVariable Long orderId) {
        return ResponseEntity.ok(orderItemService.getOrderItemsByOrderId(orderId));
    }

    @PatchMapping("/{id}/quantity")
    public ResponseEntity<OrderItemDto> updateQuantity(
    		@PathVariable Long id, 
    		@RequestParam @Min(value = 1, message = "Quantity must be at least 1") Integer quantity) {
        return ResponseEntity.ok(orderItemService.updateQuantity(id, quantity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeOrderItem(
    		@PathVariable Long id) {
        orderItemService.removeOrderItem(id);
        return ResponseEntity.noContent().build();
    }
}