package com.example.demo.dto;

import com.example.demo.model.User;
import lombok.Data;

@Data
public class UserResponseDto {
    private String id;
    private String username;
    private String email;
    private String role;
    private UserProfileDto profile;
    
    @Data
    public static class UserProfileDto {
        private String bio;
        private String picture;
        private String location;
    }
    
    public static UserResponseDto fromUser(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        
        if (user.getProfile() != null) {
            UserProfileDto profileDto = new UserProfileDto();
            profileDto.setBio(user.getProfile().getBio());
            profileDto.setPicture(user.getProfile().getPicture());
            profileDto.setLocation(user.getProfile().getLocation());
            dto.setProfile(profileDto);
        }
        
        return dto;
    }
}
