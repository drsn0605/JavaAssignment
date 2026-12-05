package com.quickserve.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.quickserve.dto.WaiterDto;
import com.quickserve.service.WaiterService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/waiters")
public class WaiterController {

    @Autowired
    private WaiterService service;

    // Add Waiter
    @PostMapping("/")
    public ResponseEntity<WaiterDto> addWaiter(@Valid @RequestBody WaiterDto dto) {
        WaiterDto created = service.addWaiter(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // Get All Waiters
    @GetMapping("/")
    public ResponseEntity<List<WaiterDto>> getAllWaiters() {
        return ResponseEntity.ok(service.getAllWaiters());
    }

    // Get Waiter By ID
    @GetMapping("/{id}")
    public ResponseEntity<WaiterDto> getWaiterById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getWaiterById(id));
    }

    // Deactivate Waiter
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWaiter(@PathVariable Long id) {
        service.deleteWaiter(id);
        return ResponseEntity.ok("Waiter deactivated successfully");
    }
}
