package com.example.LoanManagement_API.user;

import com.example.LoanManagement_API.response.ApiResponse;
import com.example.LoanManagement_API.user.dto.UpdateProfileRequest;
import com.example.LoanManagement_API.user.dto.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;
	
	@GetMapping("/me")
	public ApiResponse<UserResponse> me(Authentication auth){
		return ApiResponse.ok(userService.getProfile(auth.getName()));
	}
	
	@PutMapping("/me")
	public ApiResponse<UserResponse> update(Authentication auth, @Valid @RequestBody UpdateProfileRequest request){
		return ApiResponse.ok("Profile updated", userService.updateProfile(auth.getName(), request));
	}
}
