package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.repository.UserRepository;
import com.asit.fleet_management.security.Role;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Slf4j
@Tag(name = "Admin Management", description = "Privileged operations for managing users and roles")
@SecurityRequirement(name = "JwtSecurity")
public class AdminController {

    private final UserRepository userRepository;

    @Operation(
            summary = "Delete a user by email",
            description = "Removes a user from the system based on their unique email address. This is a destructive and transactional operation."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Request processed (Note: check body to see if user actually existed)"),
            @ApiResponse(responseCode = "401", description = "Unauthorized - Valid JWT required"),
    })
    @DeleteMapping("/user")
    @Transactional
    public ResponseEntity<String> deleteUser(
            @Parameter(description = "The email of the user to be deleted", example = "john.doe@example.com")
            @RequestParam String email){
        log.debug("Delete user is called for email: {}", email);
        Integer user = userRepository.deleteByEmail(email);
        return ResponseEntity.ok(user == 1 ? "User deleted" : "User not exist!");
    }

    @Operation(
            summary = "Add a role to a user",
            description = "Appends a new security role to an existing user's role set."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Role successfully updated"),
            @ApiResponse(responseCode = "400", description = "Invalid input - User does not exist or Role name is invalid")
    })
    @PutMapping("/role/add")
    public ResponseEntity<String> updateRole(
            @Parameter(description = "User's email", example = "admin@fleet.com") @RequestParam String email,
            @Parameter(description = "Role name", example = "ROLE_MANAGER") @RequestParam String role){
        log.debug("Update role is called for {} to {}", email, role);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AuthenticationException(HttpStatus.BAD_REQUEST, "User not exists"));

        user.getRoles().add(Role.valueOf(role.toUpperCase()));
        userRepository.save(user);
        return ResponseEntity.ok("User role updated!");
    }

    @Operation(
            summary = "Retrieve all registered users",
            description = "Returns a simplified list of all users in the fleet management system."
    )
    @GetMapping("/users")
    public List<UserDetailDto> getUserList(){
        log.debug("Get all users list is called");
        return userRepository.findAll()
                .stream()
                .map(UserDetailDto::getUserDetailFromUser)
                .toList();
    }
}