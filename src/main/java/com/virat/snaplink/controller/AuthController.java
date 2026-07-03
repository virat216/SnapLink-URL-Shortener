package com.virat.snaplink.controller;

import com.virat.snaplink.dto.ApiResponse;
import com.virat.snaplink.dto.auth.RegisterRequest;
import com.virat.snaplink.dto.auth.UserResponse;
import com.virat.snaplink.entity.User;
import com.virat.snaplink.mapper.UserMapper;
import com.virat.snaplink.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        User user = userService.register(request);
        UserResponse response = userMapper.toUserResponse(user);

        ApiResponse<UserResponse> apiResponse = ApiResponse.<UserResponse>builder()
                .success(true)
                .message("User registered successfully.")
                .data(response)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(apiResponse);
    }

}