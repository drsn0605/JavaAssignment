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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.dto.ResponseDto;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	CategoryService catservice;
	
	@Autowired
	ProductService proservice;
	
	@PostMapping("/cat/{cid}")
	public ResponseEntity<ResponseDto> create(@RequestBody ProductDto dto, @PathVariable("cid") Long cid ) {
		CategoryDto cat = catservice.retrive(cid);
		dto.setCategory(cat);
		ProductDto created = proservice.create(dto);
		ResponseDto response = new ResponseDto("Product created successfully", true, created);
//		return new ResponseEntity<>(created, HttpStatus.CREATED);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
		
	}
	
	@GetMapping()
	public ResponseEntity<ResponseDto> list() {
		List<ProductDto> dtos = proservice.list();
		ResponseDto response = new ResponseDto("All Products", true, dtos);
//		return new ResponseEntity<>(dtos, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponseDto> update(@RequestBody ProductDto dto, @PathVariable("id") Long id, @RequestParam("category") Long cid) {
		CategoryDto cat = catservice.retrive(cid);
		dto.setCategory(cat);
		ProductDto updated = proservice.update(dto, id);
		ResponseDto response = new ResponseDto("Product updated successfully", true, updated);
//		return new ResponseEntity<>(updated, HttpStatus.CREATED);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseDto> destroy(@PathVariable("id") Long id) {
		proservice.destroy(id);
		ResponseDto response = new ResponseDto("Product deleted successfully", true, null);
//		return ResponseEntity.ok("Product deleted");
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseDto> retrive(@PathVariable("id") Long id) {
		ProductDto dto = proservice.retrive(id);
		ResponseDto response = new ResponseDto("Product found", true, dto);
//		return new ResponseEntity<>(dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/category/{id}")
	public ResponseEntity<ResponseDto> findByCategor(@PathVariable("id") Long id) {
		CategoryDto cat = catservice.retrive(id);
		List<ProductDto> dtos = proservice.findByCategory(cat);
		ResponseDto response = new ResponseDto("Products found by Category", true, dtos);
//		return new ResponseEntity<>(dtos, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
}
