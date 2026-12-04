package com.example.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repo.UserRepo;
import com.example.demo.service.UserService;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	UserRepo repo;
	
	@Autowired
	ModelMapper mapper;
	
	@Override
	public UserDto create(UserDto dto) {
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
	public UserDto update(Long id, UserDto dto) {
		User user = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User", "ID", id));
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setActive(dto.isActive());
		user.setPassword(dto.getPassword());
		return mapper.map(user, UserDto.class);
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
