package com.quickserve.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickserve.entity.TableAssignment;

public interface TableAssignmentRepo extends JpaRepository<TableAssignment, Long>{

}
