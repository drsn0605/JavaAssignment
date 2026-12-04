package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.AddressDto;
import com.example.demo.dto.UserDto;

public interface AddressService {

	public AddressDto create(AddressDto dto);
	public List<AddressDto> list();
	public AddressDto update(Long id, AddressDto dto);
	public void destroy(long id);
	public AddressDto retrive(Long id);
	public List<AddressDto> findByUser(UserDto user);
}
