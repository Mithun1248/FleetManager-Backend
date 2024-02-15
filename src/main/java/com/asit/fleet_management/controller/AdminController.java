package com.asit.fleet_management.controller;

import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.repository.UserDetailRepo;
import com.asit.fleet_management.repository.UserRepository;
import com.asit.fleet_management.security.Role;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
@SecurityRequirement(name = "JwtSecurity")
public class AdminController {

	private final UserRepository userRepository;

	private final UserDetailRepo userDetailRepo;

	@DeleteMapping("/user")
	@Transactional
	public ResponseEntity<String> deleteUser(@RequestParam String email){
		userRepository.deleteByEmail(email)
				.orElseThrow(()->new AuthenticationException(HttpStatus.BAD_REQUEST,"User not exists"));
		return ResponseEntity.ok("User deleted");
	}

	@PutMapping("/role/add")
	public ResponseEntity<String> updateRole(@RequestParam String email,@RequestParam String role){
		User user = userRepository.findByEmail(email)
				.orElseThrow(()->new AuthenticationException(HttpStatus.BAD_REQUEST,"User not exists"));
		user.getRoles().add(Role.valueOf(role));
		userRepository.save(user);
		return ResponseEntity.ok("User role updated!");
	}
}
