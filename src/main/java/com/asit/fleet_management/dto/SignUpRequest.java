package com.asit.fleet_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class SignUpRequest {

	@NotBlank(message = "FirstName is mandatory")
	private String firstName;

	private String lastName;

	@Pattern(regexp="^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}$"
			,message = "Must match email pattern")
	private String email;

//	@Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[#$@!%&*?])[A-Za-z\\d#$@!%&*?]{8,}$"
//			,message = "Must match password pattern")
	@NotBlank(message = "Password is mandatory")
	private String password;
}
