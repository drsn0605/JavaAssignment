package com.quickserve.serviceImpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.quickserve.dto.BillDto;
import com.quickserve.entity.Bill;
import com.quickserve.entity.Order;
import com.quickserve.entity.OrderStatus;
import com.quickserve.payload.ResourceNotFoundException;
import com.quickserve.repo.BillRepo;
import com.quickserve.repo.OrderItemRepo;
import com.quickserve.repo.OrderRepo;
import com.quickserve.service.BillService;

@Service
public class BillServiceImpl implements BillService {

    @Autowired
    private BillRepo billRepo;

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private OrderItemRepo orderItemRepo;

    @Autowired
    private ModelMapper mapper;

    @Override
    public BillDto createBill(Long orderId) {
        Order order = orderRepo.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
        
        //status check 
        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Cannot create a bill for a cancelled order");
        }
        
        BigDecimal total = orderItemRepo.findByOrder_Id(orderId)
                .stream()
                .map(item -> item.getUnitPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Bill bill = new Bill();
        bill.setOrder(order);
        bill.setTotalAmount(total);
        bill.setCreatedAt(LocalDateTime.now());
        return toDto(billRepo.save(bill));
    }

    @Override
    public BillDto getBillById(Long id) {
        Bill bill = billRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Bill", "id", id));
        return toDto(bill);
    }

    @Override
    public BillDto getBillByOrderId(Long orderId) {
        Bill bill = billRepo.findByOrder_Id(orderId).orElseThrow(() -> new ResourceNotFoundException("Bill", "orderId", orderId));
        return toDto(bill);
    }

    private BillDto toDto(Bill bill) {
        BillDto dto = mapper.map(bill, BillDto.class);
        dto.setOrderId(bill.getOrder().getId());
        return dto;
    }
}