package com.quickserve.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quickserve.dto.MenuItemDto;
import com.quickserve.entity.MenuItem;
import com.quickserve.payload.ResourceNotFoundException;
import com.quickserve.repo.MenuItemRepo;
import com.quickserve.service.MenuItemService;

@Service
public class MenuItemServiceImpl implements MenuItemService {

    @Autowired
    private MenuItemRepo menuItemRepo;

    @Autowired
    private ModelMapper mapper;

    @Override
    public MenuItemDto addMenuItem(MenuItemDto dto) {
        MenuItem menuItem = mapper.map(dto, MenuItem.class);
        MenuItem saved = menuItemRepo.save(menuItem);
        return mapper.map(saved, MenuItemDto.class);
    }

    @Override
    public MenuItemDto getMenuItemById(Long id) {
        MenuItem menuItem = menuItemRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", id));
        return mapper.map(menuItem, MenuItemDto.class);
    }

    @Override
    public List<MenuItemDto> getAllMenuItems() {
        return menuItemRepo.findAll()
                .stream()
                .map(m -> mapper.map(m, MenuItemDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public MenuItemDto updateMenuItem(Long id, MenuItemDto dto) {
        MenuItem menuItem = menuItemRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", id));
        menuItem.setName(dto.getName());
        menuItem.setCategory(dto.getCategory());
        menuItem.setPortion(dto.getPortion());
        menuItem.setPrice(dto.getPrice());
        menuItem.setFoodType(dto.getFoodType());
        menuItem.setAvailable(dto.isAvailable());
        MenuItem updated = menuItemRepo.save(menuItem);
        return mapper.map(updated, MenuItemDto.class);
    }

    @Override
    public MenuItemDto updateAvailability(Long id, boolean available) {
        MenuItem menuItem = menuItemRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", id));
        menuItem.setAvailable(available);
        MenuItem updated = menuItemRepo.save(menuItem);
        return mapper.map(updated, MenuItemDto.class);
    }
}