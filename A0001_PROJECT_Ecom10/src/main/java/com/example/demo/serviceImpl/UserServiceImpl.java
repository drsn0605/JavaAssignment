package com.example.demo.serviceImpl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.RoleDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repo.UserRepo;
import com.example.demo.service.RoleService;
import com.example.demo.service.UserService;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	ModelMapper mapper;
	
	@Autowired
	UserRepo repo;
	
	@Autowired
	RoleService roleservice;
	
	@Override
	public UserDto create(UserDto dto, Long rid) { 
		RoleDto role = roleservice.retrive(rid);
		Set<RoleDto> roles = new HashSet<>();
		roles.add(role);
		User created = repo.save(mapper.map(dto, User.class));
		return mapper.map(created, UserDto.class);
	}

	@Override
	public List<UserDto> list() {
		List<User> ulist = repo.findAll();
		List<UserDto> dtos = ulist.stream().map(u->{
			return mapper.map(u, UserDto.class);
		}).collect(Collectors.toList());
		return dtos;
	}

	@Override
	public UserDto update(Long id, UserDto dto, Long rid) {
		RoleDto role = roleservice.retrive(rid);
		Set<RoleDto> roles = new HashSet<>();
		roles.add(role);
		User user = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User", "ID", id));
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setPassword(dto.getPassword());
		user.setMobile(dto.getMobile());
		user.setActive(dto.isActive());
		return mapper.map(repo.save(user), UserDto.class);
	}

	@Override
	public void destroy(Long id) {
		User user = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User", "ID", id));
		repo.delete(user);
	}

	@Override
	public UserDto retrive(Long id) {
		User user = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User", "ID", id));
		return mapper.map(user, UserDto.class);
	}

}
