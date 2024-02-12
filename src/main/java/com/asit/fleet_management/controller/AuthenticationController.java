package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.JwtAuthenticationResponse;
import com.asit.fleet_management.dto.RefreshTokenRequest;
import com.asit.fleet_management.dto.SignInRequest;
import com.asit.fleet_management.dto.SignUpRequest;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.security.SecurityConfig;
import com.asit.fleet_management.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {
	private final AuthenticationService authenticationService;

	@PostMapping("/sign-up")
	public ResponseEntity<User> signUp(@RequestBody SignUpRequest request) {
		return ResponseEntity.ok(authenticationService.signUp(request));
	}

	@PostMapping("/sign-in")
	public ResponseEntity<JwtAuthenticationResponse> signIn(@RequestBody SignInRequest request) {
		return ResponseEntity.ok(authenticationService.signIn(request));
	}

	@PostMapping("/refresh")
	public ResponseEntity<JwtAuthenticationResponse> refresh(@RequestBody RefreshTokenRequest request) {
		return ResponseEntity.ok(authenticationService.refreshToken(request));
	}

	@PostMapping("/sign-out")
	public ResponseEntity<String> logout(@RequestParam String email){
		if(!SecurityConfig.checkUser(email)){
			return ResponseEntity.status(400).body("User not logged in!");
		}
		SecurityConfig.removeUser(email);
		return ResponseEntity.ok("User logged out!");
	}
}
