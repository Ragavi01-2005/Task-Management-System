package com.example.Task.Management.service;

import com.example.Task.Management.entity.User;
import com.example.Task.Management.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> login(String userId, String password) {
        return userRepository.findByUserIdAndPassword(userId, password);
    }
}