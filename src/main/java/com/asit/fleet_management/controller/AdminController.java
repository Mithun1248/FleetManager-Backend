package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.repository.UserRepository;
import com.asit.fleet_management.security.Role;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
@SecurityRequirement(name = "JwtSecurity")
@Slf4j
public class AdminController {

	private final UserRepository userRepository;

	@DeleteMapping("/user")
	@Transactional
	public ResponseEntity<String> deleteUser(@RequestParam String email){
		log.debug("Delete user is called");
		Integer user = userRepository.deleteByEmail(email);
		return ResponseEntity.ok(user==1?"User deleted":"User not exist!");
	}

	@PutMapping("/role/add")
	public ResponseEntity<String> updateRole(@RequestParam String email,@RequestParam String role){
		log.debug("Update role is called");
		User user = userRepository.findByEmail(email)
				.orElseThrow(()->new AuthenticationException(HttpStatus.BAD_REQUEST,"User not exists"));
		user.getRoles().add(Role.valueOf(role.toUpperCase()));
		userRepository.save(user);
		return ResponseEntity.ok("User role updated!");
	}

	@GetMapping("/users")
	public List<UserDetailDto> getUserList(){
		log.debug("Get all users list is called");
		return userRepository.findAll()
				.stream()
				.map(UserDetailDto::getUserDetailFromUser)
				.toList();
	}
}
