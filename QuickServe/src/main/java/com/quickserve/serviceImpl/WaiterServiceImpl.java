package com.quickserve.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quickserve.dto.WaiterDto;
import com.quickserve.entity.Waiter;
import com.quickserve.payload.ResourceNotFoundException;
import com.quickserve.repo.WaiterRepo;
import com.quickserve.service.WaiterService;

@Service
public class WaiterServiceImpl implements WaiterService {

    @Autowired
    private WaiterRepo repo;

    @Autowired
    private ModelMapper mapper;

    @Override
    public WaiterDto addWaiter(WaiterDto dto) {
        Waiter waiter = mapper.map(dto, Waiter.class);
        Waiter saved = repo.save(waiter);
        return mapper.map(saved, WaiterDto.class);
    }

    @Override
    public List<WaiterDto> getAllWaiters() {
//        return repo.findAll()
//                .stream()
//                .map(w -> mapper.map(w, WaiterDto.class))
//                .collect(Collectors.toList());
    	
    	//findAll() - fetches all waiters.
    	//stream() - converts the list into a Stream.
    	//map() - converts each Waiter entity into WaiterDto.
    	//collect() - converts the Stream back into a List.
    	//return - directly returns the result.
        
        
        List<Waiter> wlist = repo.findAll();
        List<WaiterDto> dtos = wlist.stream().map(w->{
        	return mapper.map(w, WaiterDto.class);
        }).collect(Collectors.toList());
        return dtos;
    }

    @Override
    public WaiterDto getWaiterById(Long id) {
        Waiter waiter = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Waiter", "Long", id));
        return mapper.map(waiter, WaiterDto.class);
    }

    @Override
    public void deleteWaiter(Long id) {
        Waiter waiter = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Waiter", "Long", id));
        waiter.setActive(false);
        repo.save(waiter);
        
        //Important: Notice that deleteWaiter() doesn't permanently delete the waiter. It marks the waiter inactive. 
        //This preserves historical order records and waiter information.
    }
}
