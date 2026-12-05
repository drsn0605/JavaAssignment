package com.quickserve.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.quickserve.dto.RestaurantTableDto;
import com.quickserve.service.RestaurantTableService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tables")
public class RestaurantTableController {

	@Autowired
	private RestaurantTableService service;

	// Create Restaurant Table
	@PostMapping("/")
	public ResponseEntity<RestaurantTableDto> addTable(@Valid @RequestBody RestaurantTableDto dto) {
		RestaurantTableDto created = service.addTable(dto);
		return new ResponseEntity<>(created, HttpStatus.CREATED);
	}

	// Get All Restaurant Tables
	@GetMapping("/")
	public ResponseEntity<List<RestaurantTableDto>> allTables() {
		List<RestaurantTableDto> tables = service.allTables();
		return ResponseEntity.ok(tables);
	}

	// Get Restaurant Table By ID
	@GetMapping("/{id}")
	public ResponseEntity<RestaurantTableDto> getTableById(@PathVariable Long id) {
		RestaurantTableDto table = service.getTableById(id);
		return ResponseEntity.ok(table);
	}

	// Delete Restaurant Table
	@DeleteMapping("/{id}")
	public ResponseEntity<String> destroy(@PathVariable Long id) {
		service.destroy(id);
		return ResponseEntity.ok("Restaurant table deleted successfully");
	}
}
