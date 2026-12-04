package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.UserDto;

public interface UserService {

	public UserDto create(UserDto dto, Long rid);
	public List<UserDto> list();
	public UserDto update(Long id, UserDto dto, Long rid);
	public void destroy(Long id);
	public UserDto retrive(Long id);
	
}
