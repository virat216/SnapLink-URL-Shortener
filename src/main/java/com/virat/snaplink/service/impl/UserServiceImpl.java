package com.virat.snaplink.service.impl;

import com.virat.snaplink.dto.auth.LoginRequest;
import com.virat.snaplink.dto.auth.LoginResponse;
import com.virat.snaplink.dto.auth.RegisterRequest;
import com.virat.snaplink.entity.User;
import com.virat.snaplink.enums.Role;
import com.virat.snaplink.exception.EmailAlreadyExistsException;
import com.virat.snaplink.mapper.UserMapper;
import com.virat.snaplink.repository.UserRepository;
import com.virat.snaplink.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists.");
        }

        User user = userMapper.toEntity(request);

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(Role.ROLE_USER);

        return userRepository.save(user);
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        return null;
    }
}