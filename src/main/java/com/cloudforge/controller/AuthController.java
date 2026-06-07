package com.cloudforge.controller;

import com.cloudforge.dto.AuthResponse;
import com.cloudforge.dto.LoginRequest;
import com.cloudforge.dto.RegisterRequest;
import com.cloudforge.entity.User;
import com.cloudforge.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public User register(
            @RequestBody RegisterRequest request
    ){

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(request.getPassword())
                .build();

        return userService.register(user);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request
    ){

        String token =
                userService.login(
                        request.getEmail(),
                        request.getPassword()
                );

        return new AuthResponse(
                token
        );
    }
}
