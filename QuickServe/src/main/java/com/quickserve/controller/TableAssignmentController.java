package com.quickserve.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.quickserve.dto.TableAssignmentDto;
import com.quickserve.service.TableAssignmentService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/assignments")
public class TableAssignmentController {

    @Autowired
    private TableAssignmentService service;

    // Assign Table to Waiter
    @PostMapping("/")
    public ResponseEntity<TableAssignmentDto> assignTable(@Valid @RequestBody TableAssignmentDto dto) {
        TableAssignmentDto assigned = service.assignTable(dto);
        return new ResponseEntity<>(assigned, HttpStatus.CREATED);
    }

    // Get All Assignments
    @GetMapping("/")
    public ResponseEntity<List<TableAssignmentDto>> getAllAssignments() {
        List<TableAssignmentDto> assignments = service.getAllAssignments();
        return ResponseEntity.ok(assignments);
    }

    // Get Assignment By ID
    @GetMapping("/{id}")
    public ResponseEntity<TableAssignmentDto> getAssignmentById(@PathVariable Long id) {
        TableAssignmentDto assignment = service.getAssignmentById(id);
        return ResponseEntity.ok(assignment);
    }

    // Remove Table Assignment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeAssignment(@PathVariable Long id) {
        service.removeAssignment(id);
        return ResponseEntity.noContent().build();
    }
}

