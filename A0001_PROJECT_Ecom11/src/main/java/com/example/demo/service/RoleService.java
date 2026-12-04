package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.RoleDto;

public interface RoleService {

	public RoleDto create(RoleDto dto);
	public List<RoleDto> list();
	public RoleDto update(Long id, RoleDto dto);
	public void destroy(Long id);
	public RoleDto retrive(Long id);
}
