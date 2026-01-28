package com.ecommerce.service;

import com.ecommerce.model.entity.User;
import com.ecommerce.model.enums.Role;
import com.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    /**
     * Register new user
     */
    public User registerUser(String email, String password, String name) {

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already registered");
        }

        User user = User.builder()
                .email(email)
                .password(password) // (later we will encode with Spring Security)
                .name(name)
                .role(Role.CUSTOMER)
                .build();

        return userRepository.save(user);
    }

    /**
     * Login user
     */
    public User login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }

    /**
     * Get user profile with orders
     */
    public User getUserProfile(Integer userId) {
        return userRepository.findUserWithOrders(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    /**
     * Update profile name
     */
    public User updateName(Integer userId, String newName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(newName);
        return userRepository.save(user);
    }
}