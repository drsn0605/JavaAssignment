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

import com.example.demo.dto.RoleDto;
import com.example.demo.dto.UserDto;
import com.example.demo.service.RoleService;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService userservice;

	@Autowired
	RoleService roleservice;

	@PostMapping("/{id}")
	public ResponseEntity<UserDto> create(@RequestBody UserDto dto, @PathVariable("rid") Long rid) {
		RoleDto role = roleservice.retrive(rid);
		dto.setRole(role);
		UserDto created = userservice.create(dto);
		return new ResponseEntity<>(created, HttpStatus.CREATED);
	}

	@GetMapping()
	public ResponseEntity<List<UserDto>> list() {
		List<UserDto> dtos = userservice.list();
		return new ResponseEntity<>(dtos, HttpStatus.OK);
	}

	@PutMapping("/{id}")
	public ResponseEntity<UserDto> update(@RequestBody UserDto dto, @PathVariable("id") Long id,
			@RequestParam("role") Long rid) {
		RoleDto role = roleservice.retrive(rid);
		dto.setRole(role);
		UserDto updated = userservice.update(id, dto);
		return new ResponseEntity<>(updated, HttpStatus.CREATED);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> destrot(@PathVariable("id") Long id) {
		userservice.destroy(id);
		return ResponseEntity.ok("User deleted");
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserDto> retrive(@PathVariable("id") Long id) {
		UserDto dto = userservice.retrive(id);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

}
