package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public Optional<User> getUserById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return Optional.empty();
        }
        return userRepository.findById(id);
    }
    
    public User createUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User must not be null");
        }
        return userRepository.save(user);
    }
    
    public List<User> searchUsersByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return List.of();
        }
        // Use safe query method
        return userRepository.findByUsername(username);
    }
    
    public boolean deleteUser(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
