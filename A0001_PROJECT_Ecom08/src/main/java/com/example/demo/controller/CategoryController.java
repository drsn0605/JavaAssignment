package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.ResponseDto;
import com.example.demo.service.CategoryService;

@RestController
@RequestMapping("/category")
public class CategoryController {

	@Autowired
	CategoryService catservice;
	
	@PostMapping("/")
	public ResponseEntity<ResponseDto> create(@RequestBody CategoryDto dto) {
		CategoryDto created = catservice.create(dto);
		ResponseDto response = new ResponseDto("Category created successfully", true, created);
//		return new ResponseEntity<>(created, HttpStatus.CREATED);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping()
	public ResponseEntity<ResponseDto> list() {
		List<CategoryDto> dtos = catservice.list();
		ResponseDto response = new ResponseDto("All Categories", true, dtos);
//		return new ResponseEntity<>(dtos, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponseDto> update(@RequestBody CategoryDto dto, @PathVariable("id") Long id) {
		CategoryDto updated = catservice.update(dto, id);
		ResponseDto response = new ResponseDto("Category updated successfully", true, updated);
//		return new ResponseEntity<>(updated, HttpStatus.CREATED);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseDto> destroy(@PathVariable("id") Long id) {
		catservice.destroy(id);
		ResponseDto response = new ResponseDto("Category deleted successfully", true, null);
//		return ResponseEntity.ok("Category deleted");
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseDto> retrive(@PathVariable("id") Long id) {
		CategoryDto dto = catservice.retrive(id);
		ResponseDto response = new ResponseDto("Category found", true, dto);
//		return new ResponseEntity<>(dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
}
