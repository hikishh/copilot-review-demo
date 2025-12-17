package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    // Issue #8: Exposing sensitive data - returns passwords
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    
    // Issue #9: NullPointerException - no null check
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getUserById(@PathVariable String id) {
        User user = userService.getUserById(id).orElse(null);
        
        // NPE: accessing user properties without null check
        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("username", user.getUsername());
        response.put("email", user.getEmail());
        // NPE: profile might be null
        response.put("bio", user.getProfile().getBio());
        response.put("picture", user.getProfile().getPicture());
        
        return ResponseEntity.ok(response);
    }
    
    // Issue #10: NoSQL injection through search
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(@RequestParam String username) {
        // Using unsafe search method that's vulnerable to NoSQL injection
        List<User> users = userService.searchUsersByUsername(username);
        return ResponseEntity.ok(users);
    }
    
    // Issue #11: No input validation
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        // No validation - accepting any input including null fields
        User created = userService.createUser(user);
        return ResponseEntity.ok(created);
    }
    
    // Issue #12: No authentication/authorization
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteUser(@PathVariable String id) {
        // Anyone can delete any user - no security check
        userService.deleteUser(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User deleted");
        return ResponseEntity.ok(response);
    }
}
