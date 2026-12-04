package com.quickserve.service;

import java.util.List;

import com.quickserve.dto.MenuItemDto;

public interface MenuItemService {

    MenuItemDto addMenuItem(MenuItemDto dto);
    MenuItemDto getMenuItemById(Long id);
    List<MenuItemDto> getAllMenuItems();
    MenuItemDto updateMenuItem(Long id, MenuItemDto dto);
    MenuItemDto updateAvailability(Long id, boolean available);
}