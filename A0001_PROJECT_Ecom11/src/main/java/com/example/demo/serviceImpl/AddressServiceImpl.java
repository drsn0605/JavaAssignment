package com.example.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AddressDto;
import com.example.demo.model.Address;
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
	public AddressDto update(Long id, AddressDto dto) {
		Address adr = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Address", "ID", id));
		adr.setName(dto.getName());
		adr.setAddressLine1(dto.getAddressLine1());
		adr.setAddresstype(dto.getAddresstype());
		adr.setCity(dto.getCity());
		adr.setCountry(dto.getCountry());
		adr.setState(dto.getState());
		adr.setPincode(dto.getPincode());
		adr.setMobile(dto.getMobile());
		adr.setDefaultAddress(dto.isDefaultAddress());
		return mapper.map(repo.save(adr), AddressDto.class);
	}

	@Override
	public void destroy(Long id) {
		Address adr = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Address", "ID", id));
		repo.delete(adr);
	}

	@Override
	public AddressDto retrive(Long id) {
		Address adr = repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Address", "ID", id));
		return mapper.map(adr, AddressDto.class);
	}

}
