package com.quickserve.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickserve.entity.MenuItem;

public interface MenuItemRepo extends JpaRepository<MenuItem, Long>{

}
