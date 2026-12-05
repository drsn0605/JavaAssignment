package com.quickserve.serviceImpl;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.quickserve.dto.AppUserDto;
import com.quickserve.dto.CreateAppUserRequest;
import com.quickserve.entity.AppUser;
import com.quickserve.repo.AppUserRepo;
import com.quickserve.service.AppUserService;

@Service
public class AppUserServiceImpl implements AppUserService {

    private final AppUserRepo appUserRepo;
    private final PasswordEncoder passwordEncoder;

    //constructor injection
    public AppUserServiceImpl(AppUserRepo appUserRepo, PasswordEncoder passwordEncoder) {
        this.appUserRepo = appUserRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional    //@Transactional asks Spring to run the database work as one transaction. If saving fails, the transaction can roll back.
    public AppUserDto createUser(CreateAppUserRequest request) {
        
    	//First, it checks for a duplicate username:
    	if (appUserRepo.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Username is already taken");
        }
    	//If the username already exists, it stops and returns an HTTP 409 Conflict error. Otherwise it continues.
    	
    	//Next, it creates an entity and copies over the account details:
        AppUser user = new AppUser();
        user.setUsername(request.getUsername());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        //The request contains a plain-text password, but the database receives only its encoded hash. 
        //The service never stores the original password.
        user.setRole(request.getRole());
        user.setActive(true);

        //Then it saves the entity:
        AppUser savedUser = appUserRepo.save(user);
        return toDto(savedUser);   //Returning a safe response
    }

    //The helper converts the entity to AppUserDto:
    private AppUserDto toDto(AppUser user) {
        AppUserDto dto = new AppUserDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setRole(user.getRole());
        dto.setActive(user.isActive());
        return dto;
        //Notice that it does not copy passwordHash into the DTO. 
        //So the API response can include the account ID, username, role, and active status- 
        //without exposing the stored password hash.
    }
    
    //In short:
    //Request with plain password → check username → hash password → save AppUser entity → return password-free AppUserDto.
}