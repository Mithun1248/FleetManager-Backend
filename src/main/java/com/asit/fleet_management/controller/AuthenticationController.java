package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.*;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.service.AuthenticationService;
import com.asit.fleet_management.util.AuthUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "Endpoints for User Registration, Login, and Credential Management")
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @Operation(summary = "Register a new user", description = "Creates a new user account in the system.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User registered successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data (Validation failed)")
    })
    @PostMapping("/sign-up")
    public ResponseEntity<SignUpResponse> signUp(@Valid @RequestBody SignUpRequest request) {
        log.debug("SignUp method is called for: {}", request.getEmail());
        return ResponseEntity.ok(authenticationService.signUp(request));
    }

    @Operation(summary = "Authenticate user", description = "Returns a JWT Access Token and Refresh Token upon successful credentials.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully authenticated"),
            @ApiResponse(responseCode = "403", description = "Invalid credentials")
    })
    @PostMapping("/sign-in")
    public ResponseEntity<JwtAuthenticationResponse> signIn(@RequestBody SignInRequest request) {
        return ResponseEntity.ok(authenticationService.signIn(request));
    }

    @Operation(summary = "Refresh JWT Token", description = "Use the Refresh Token to obtain a new Access Token without re-logging.")
    @PostMapping("/refresh")
    public ResponseEntity<JwtAuthenticationResponse> refresh(@RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(authenticationService.refreshToken(request));
    }

    @Operation(summary = "Invalidate user session", description = "Removes the user session from the active registry.")
    @PostMapping("/sign-out")
    public ResponseEntity<String> logout(
            @Parameter(description = "Email of the user to log out", example = "dev@asit.com")
            @RequestParam String email) throws AuthenticationException {
        if (!AuthUtil.checkUser(email)) {
            throw new AuthenticationException(HttpStatus.BAD_REQUEST,"User not logged!");
        }
        AuthUtil.removeUser(email);
        return ResponseEntity.ok("User logged out!");
    }

    @Operation(summary = "Initiate password recovery", description = "Generates and returns an OTP for password reset (Development: OTP is returned in response).")
    @GetMapping("/forgotPassword")
    public ResponseEntity<Integer> getOtp(@RequestParam String email){
        Integer rn = AuthUtil.addUserOtp(email);
        return ResponseEntity.ok(rn);
    }

    @Operation(summary = "Verify recovery OTP", description = "Checks if the provided OTP matches the one generated for the user.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "OTP verified successfully"),
            @ApiResponse(responseCode = "403", description = "Invalid or expired OTP")
    })
    @PostMapping("/forgotPassword")
    public ResponseEntity<String> checkOtp(@RequestParam String email, @RequestParam Integer otp){
        if(AuthUtil.getUserOtp(email).equals(otp))
            return ResponseEntity.ok("Otp verified");
        return ResponseEntity.status(403).body("Otp not valid or Otp doesn't exist!");
    }
}