package com.proj.human_resource_management_system.service;

import com.proj.human_resource_management_system.dto.*;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}