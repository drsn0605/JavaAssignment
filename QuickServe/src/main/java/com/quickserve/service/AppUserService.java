package com.quickserve.service;

import com.quickserve.dto.AppUserDto;
import com.quickserve.dto.CreateAppUserRequest;

public interface AppUserService {

    AppUserDto createUser(CreateAppUserRequest request);
}