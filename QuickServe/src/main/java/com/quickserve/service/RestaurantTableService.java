package com.quickserve.service;

import java.util.List;

import com.quickserve.dto.RestaurantTableDto;

public interface RestaurantTableService {

	public RestaurantTableDto addTable(RestaurantTableDto dto);
	public List<RestaurantTableDto> allTables();
	public RestaurantTableDto getTableById(Long id);
	public void destroy(Long id);
	
	//Note: Interface methods are implicitly public abstract, so writing public is optional.
	//It's perfectly fine to include it for readability.
}
