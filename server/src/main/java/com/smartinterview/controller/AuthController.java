package com.smartinterview.controller;

import com.smartinterview.model.User;
import com.smartinterview.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000") // Allows React to connect
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public String registerUser(@RequestBody User user) {
        return authService.registerUser(user);
    }

    @PostMapping("/login")
    public User loginUser(@RequestBody User user) {
        return authService.loginUser(user.getUsername(), user.getPassword());
    }
}