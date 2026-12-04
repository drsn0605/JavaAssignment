package com.example.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AddressDto;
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
		Address created = repo.save(mapper.map(dto, Address.class));
		return mapper.map(created, AddressDto.class);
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
	public AddressDto update(AddressDto dto, Long id) {
		Address ad = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Address", "ID", id));
		ad.setAddressLine(dto.getAddressLine());
		ad.setCity(dto.getCity());
		ad.setState(dto.getState());
		ad.setPincode(dto.getPincode());
		ad.setCountry(dto.getCountry());
		ad.setDefault(dto.isDefault());
//		ad.setUser(mapper.map(dto.getUser(), User.class));
		return mapper.map(repo.save(ad), AddressDto.class);
	}

	@Override
	public void destroy(Long id) {
		Address ad = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Address", "ID", id));
		repo.delete(ad);
	}

	@Override
	public AddressDto retrive(Long id) {
		Address ad = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Address", "ID", id));
		return mapper.map(ad, AddressDto.class);
	}

	@Override
	public List<AddressDto> findByUser(User user) {
		List<Address> alist = repo.findByUser(user);
		List<AddressDto> dtos = alist.stream().map(a->{
			return mapper.map(a, AddressDto.class);
		}).collect(Collectors.toList());
		return dtos;
	}

}
