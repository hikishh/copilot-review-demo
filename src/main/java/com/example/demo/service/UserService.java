package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    
    // Issue #2: Missing dependency injection - field not autowired
    private UserRepository userRepository;
    
    // Issue #3: No constructor for dependency injection
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public Optional<User> getUserById(String id) {
        return userRepository.findById(id);
    }
    
    public User createUser(User user) {
        // Issue #4: No input validation
        // Accepting null or invalid users without checks
        return userRepository.save(user);
    }
    
    public List<User> searchUsersByUsername(String username) {
        // Issue #5: Using unsafe query method
        return userRepository.findByUsernameUnsafe(username);
    }
    
    public void deleteUser(String id) {
        // Issue #6: No existence check before deletion
        userRepository.deleteById(id);
    }
}
