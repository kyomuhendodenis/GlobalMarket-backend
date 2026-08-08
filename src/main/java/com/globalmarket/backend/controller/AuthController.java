package com.globalmarket.backend.controller;

import com.globalmarket.backend.dto.AuthResponse;
import com.globalmarket.backend.dto.LoginRequest;
import com.globalmarket.backend.dto.RegisterRequest;
import com.globalmarket.backend.model.User;
import com.globalmarket.backend.security.JwtService;
import com.globalmarket.backend.service.UserService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;


    public AuthController(
            UserService userService,
            JwtService jwtService
    ) {
        this.userService = userService;
        this.jwtService = jwtService;
    }


    @PostMapping("/register")
    public User register(
            @RequestBody RegisterRequest request
    ) {

        return userService.register(request);

    }


    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request
    ) {

        User user = userService.login(request);

        String token =
                jwtService.generateToken(user.getEmail());


        return new AuthResponse(token);

    }

}