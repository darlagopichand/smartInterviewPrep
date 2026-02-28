package com.smartinterview.service;

import com.smartinterview.model.User;
import com.smartinterview.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Logic for User Registration (Signup)
    public String registerUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return "Error: Email is already in use!";
        }

        // Encrypt the password for security
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Default role for new users
        if (user.getRole() == null) {
            user.setRole("ROLE_STUDENT");
        }

        userRepository.save(user);
        return "User registered successfully!";
    }

    // Logic for User Login
    public User loginUser(String username, String password) {
        Optional<User> user = userRepository.findByUsername(username);

        // Check if user exists and password matches the encrypted version in DB
        if (user.isPresent() && passwordEncoder.matches(password, user.get().getPassword())) {
            return user.get();
        }
        return null;
    }
}