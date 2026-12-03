package com.quickserve.service;

import java.util.List;
import com.quickserve.dto.WaiterDto;

public interface WaiterService {

    WaiterDto addWaiter(WaiterDto dto);
    List<WaiterDto> getAllWaiters();
    WaiterDto getWaiterById(Long id);
    void deleteWaiter(Long id);
}
