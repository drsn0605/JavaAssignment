package com.quickserve.service;

import com.quickserve.dto.BillDto;

public interface BillService {

    BillDto createBill(Long orderId);
    BillDto getBillById(Long id);
    BillDto getBillByOrderId(Long orderId);
}