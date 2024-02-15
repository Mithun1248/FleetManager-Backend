package com.asit.fleet_management.controller;

import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.repository.UserRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
@SecurityRequirement(name = "JwtSecurity")
public class AdminController {

	private final UserRepository userRepository;

	@DeleteMapping("/user")
	public ResponseEntity<String> deleteUser(@RequestParam String email){
		User user = userRepository.findByEmail(email)
				.orElseThrow(()->new AuthenticationException(HttpStatus.BAD_REQUEST,"User not exists"));
		return ResponseEntity.ok("User saved");

	}
}
