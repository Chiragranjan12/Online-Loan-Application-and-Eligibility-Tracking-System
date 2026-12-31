package com.example.LoanManagement_API.user.dto;

import com.example.LoanManagement_API.user.Role;
import com.example.LoanManagement_API.user.User;

public record UserResponse(Long id, String fullName, String email, String phone, String address, Role role) {

    public static UserResponse from(User u) {
        return new UserResponse(u.getId(), u.getFullName(), u.getEmail(), u.getPhone(), u.getAddress(), u.getRole());
    }
}