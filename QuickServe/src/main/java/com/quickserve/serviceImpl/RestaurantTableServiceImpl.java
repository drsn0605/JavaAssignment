package com.quickserve.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quickserve.dto.RestaurantTableDto;
import com.quickserve.entity.RestaurantTable;
import com.quickserve.payload.ResourceNotFoundException;
import com.quickserve.repo.RestaurantTableRepo;
import com.quickserve.service.RestaurantTableService;

@Service
public class RestaurantTableServiceImpl implements RestaurantTableService {

	@Autowired
	RestaurantTableRepo repo;

	@Autowired
	ModelMapper mapper;

	@Override
	public RestaurantTableDto addTable(RestaurantTableDto dto) {
		RestaurantTable created = repo.save(mapper.map(dto, RestaurantTable.class));
		return mapper.map(created, RestaurantTableDto.class);
	}

	@Override
	public List<RestaurantTableDto> allTables() {
		List<RestaurantTable> tlist = repo.findAll();
		List<RestaurantTableDto> dtos = tlist.stream().map(t -> {
			return mapper.map(t, RestaurantTableDto.class);
		}).collect(Collectors.toList());
		return dtos;
	}

	@Override
	public RestaurantTableDto getTableById(Long id) {
		RestaurantTable table = repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("RestaurantTable", "Long", id));
		return mapper.map(table, RestaurantTableDto.class);
	}

	@Override
	public void destroy(Long id) {
		RestaurantTable table = repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("RestaurantTable", "Long", id));
		repo.delete(table);

	}

}
