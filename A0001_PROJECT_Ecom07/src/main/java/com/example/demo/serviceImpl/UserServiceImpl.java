package com.example.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDto;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.payload.DuplicateResourceException;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repo.UserRepo;
import com.example.demo.service.UserService;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	UserRepo repo;
	
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Override
	public UserDto create(UserDto dto) {
		
		if(repo.existsByEmail(dto.getEmail())) {
			throw new DuplicateResourceException("Email already exist.");
		}
		
		dto.setPass(encoder.encode(dto.getPass()));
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
	public UserDto update(UserDto dto, Long id) {
		User u = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User", "ID", id));
		u.setName(dto.getName());
		u.setPass(dto.getPass());
		u.setEmail(dto.getEmail());
		u.setCreatedAt(dto.getCreatedAt());
		u.setActive(dto.isActive());
		u.setRole(mapper.map(dto.getRole(), Role.class));
		return mapper.map(repo.save(u), UserDto.class);
	}

	@Override
	public void destroy(Long id) {
		User u = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User", "ID", id));
		repo.delete(u);
	}

	@Override
	public UserDto retrive(Long id) {
		User u = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User", "ID", id));
		return mapper.map(u, UserDto.class);
	}

}
