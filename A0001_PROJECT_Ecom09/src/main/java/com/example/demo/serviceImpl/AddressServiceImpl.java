package com.example.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AddressDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Address;
import com.example.demo.model.User;
import com.example.demo.payload.ResourceNotFoundException;
import com.example.demo.repo.AddressRepo;
import com.example.demo.service.AddressService;

@Service
public class AddressServiceImpl implements AddressService{

	@Autowired
	AddressRepo repo;
	
	@Autowired
	ModelMapper mapper;
	
	@Override
	public AddressDto create(AddressDto dto) {
		Address adr = repo.save(mapper.map(dto, Address.class));
		return mapper.map(adr, AddressDto.class);
	}

	@Override
	public List<AddressDto> list() {
		List<Address> alist = repo.findAll();
		List<AddressDto> dtos = alist.stream().map(a->{
			return mapper.map(a, AddressDto.class);
		}).collect(Collectors.toList());
		return dtos;
	}

	@Override
	public AddressDto update(Long id, AddressDto dto) {
		Address adr = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Address", "ID", id));
		adr.setName(dto.getName());
		adr.setMobile(dto.getMobile());
		adr.setAddressLine1(dto.getAddressLine1());
		adr.setCity(dto.getCity());
		adr.setState(dto.getState());
		adr.setCountry(dto.getCountry());
		adr.setPincode(dto.getPincode());
		adr.setDefaultAddress(dto.isDefaultAddress());
		adr.setAddressType(dto.getAddressType());
		return mapper.map(repo.save(adr), AddressDto.class);
	}

	@Override
	public void destroy(long id) {
		Address adr = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Address", "ID", id));
		repo.delete(adr);
	}

	@Override
	public AddressDto retrive(Long id) {
		Address adr = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Address", "ID", id));
		return mapper.map(adr, AddressDto.class);
	}

	@Override
	public List<AddressDto> findByUser(UserDto user) {
		List<Address> alist = repo.findByUser(mapper.map(user, User.class));
		List<AddressDto> dtos = alist.stream().map(a->{
			return mapper.map(a, AddressDto.class);
		}).collect(Collectors.toList());
		return dtos;
	}

}
