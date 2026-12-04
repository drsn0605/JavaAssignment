package com.quickserve.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quickserve.dto.TableAssignmentDto;
import com.quickserve.entity.RestaurantTable;
import com.quickserve.entity.TableAssignment;
import com.quickserve.entity.Waiter;
import com.quickserve.payload.ResourceNotFoundException;
import com.quickserve.repo.RestaurantTableRepo;
import com.quickserve.repo.TableAssignmentRepo;
import com.quickserve.repo.WaiterRepo;
import com.quickserve.service.TableAssignmentService;

@Service
public class TableAssignmentServiceImpl implements TableAssignmentService {

    @Autowired
    private TableAssignmentRepo assignmentRepo;

    @Autowired
    private WaiterRepo waiterRepo;

    @Autowired
    private RestaurantTableRepo tableRepo;

    @Autowired
    private ModelMapper mapper;

    // Assign Table to Waiter
    @Override
    public TableAssignmentDto assignTable(TableAssignmentDto dto) {

        Waiter waiter = waiterRepo.findById(dto.getWaiterId()).orElseThrow(() -> new ResourceNotFoundException("Waiter", "id", dto.getWaiterId()));
        RestaurantTable table = tableRepo.findById(dto.getRestaurantTableId()).orElseThrow(() -> new ResourceNotFoundException("RestaurantTable", "id", dto.getRestaurantTableId()));
        
//        System.out.println("Waiter ID: " + dto.getWaiterId());
//        System.out.println("Table ID: " + dto.getRestaurantTableId());
        
        TableAssignment assignment = new TableAssignment();
        assignment.setWaiter(waiter);
        assignment.setRestaurantTable(table);
        assignment.setAssignedAt(LocalDateTime.now());
        assignment.setActive(true);
        TableAssignment saved = assignmentRepo.save(assignment);
        return mapper.map(saved, TableAssignmentDto.class);
    }

    // Get All Assignments
    @Override
    public List<TableAssignmentDto> getAllAssignments() {

        List<TableAssignment> assignments = assignmentRepo.findAll();
        return assignments.stream()
                .map(a -> {
                    TableAssignmentDto dto = new TableAssignmentDto();
                    dto.setId(a.getId());
                    dto.setWaiterId(a.getWaiter().getId());
                    dto.setRestaurantTableId(a.getRestaurantTable().getId());
                    dto.setAssignedAt(a.getAssignedAt());
                    dto.setActive(a.isActive());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // Get Assignment By ID
    @Override
    public TableAssignmentDto getAssignmentById(Long id) {

        TableAssignment assignment = assignmentRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("TableAssignment", "id", id));
        TableAssignmentDto dto = new TableAssignmentDto();
        dto.setId(assignment.getId());
        dto.setWaiterId(assignment.getWaiter().getId());
        dto.setRestaurantTableId(assignment.getRestaurantTable().getId());
        dto.setAssignedAt(assignment.getAssignedAt());
        dto.setActive(assignment.isActive());
        return dto;
    }

    // Remove Assignment
    @Override
    public void removeAssignment(Long id) {
        TableAssignment assignment = assignmentRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("TableAssignment", "id", id));
        assignment.setActive(false);
        assignmentRepo.save(assignment);
    }
}
