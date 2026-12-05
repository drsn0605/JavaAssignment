package com.quickserve.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.quickserve.dto.AppUserDto;
import com.quickserve.dto.CreateAppUserRequest;
import com.quickserve.service.AppUserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class AppUserController {

    private final AppUserService appUserService;

    public AppUserController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @PostMapping
    public ResponseEntity<AppUserDto> createUser(@Valid @RequestBody CreateAppUserRequest request) {
        AppUserDto createdUser = appUserService.createUser(request);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }
}