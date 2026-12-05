package com.quickserve.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.quickserve.dto.BillDto;
import com.quickserve.service.BillService;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    @Autowired
    private BillService billService;
   
    @PostMapping("/order/{orderId}")
    public ResponseEntity<BillDto> createBill(@PathVariable Long orderId) {
        BillDto bill = billService.createBill(orderId);
        return new ResponseEntity<>(bill, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BillDto> getBillById(@PathVariable Long id) {
        return ResponseEntity.ok(billService.getBillById(id));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<BillDto> getBillByOrderId(
            @PathVariable Long orderId) {
        return ResponseEntity.ok(billService.getBillByOrderId(orderId));
    }
}