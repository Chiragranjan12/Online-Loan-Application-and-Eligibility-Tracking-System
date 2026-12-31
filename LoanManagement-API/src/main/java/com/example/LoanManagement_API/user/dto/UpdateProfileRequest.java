package com.example.LoanManagement_API.user.dto;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdateProfileRequest (
	@NotBlank @Size (max=100) String fullName,
	@Pattern(regexp = "\\d{10, 15}", message = "must be 10 and 15 digits") String phone,
	@Size(max=255) String address){
	
}


