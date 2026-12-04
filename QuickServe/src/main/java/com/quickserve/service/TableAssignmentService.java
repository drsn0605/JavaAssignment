package com.quickserve.service;

import java.util.List;

import com.quickserve.dto.TableAssignmentDto;

public interface TableAssignmentService {

    TableAssignmentDto assignTable(TableAssignmentDto dto);
    List<TableAssignmentDto> getAllAssignments();
    TableAssignmentDto getAssignmentById(Long id);
    void removeAssignment(Long id);
}

