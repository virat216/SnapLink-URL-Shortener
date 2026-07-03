package com.virat.snaplink.service;

import com.virat.snaplink.dto.auth.LoginRequest;
import com.virat.snaplink.dto.auth.LoginResponse;
import com.virat.snaplink.dto.auth.RegisterRequest;
import com.virat.snaplink.entity.User;

public interface UserService {

    User register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}