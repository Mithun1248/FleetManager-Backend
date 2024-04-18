package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.*;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.service.AuthenticationService;
import com.asit.fleet_management.util.AuthUtil;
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
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @PostMapping("/sign-up")
    public ResponseEntity<SignUpResponse> signUp(@Valid @RequestBody SignUpRequest request) {
        log.debug("SignUp method is called");
        return ResponseEntity.ok(authenticationService.signUp(request));
    }

    @PostMapping("/sign-in")
    public ResponseEntity<JwtAuthenticationResponse> signIn(@RequestBody SignInRequest request) {
        log.debug("SignIn method is called");
        return ResponseEntity.ok(authenticationService.signIn(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtAuthenticationResponse> refresh(@RequestBody RefreshTokenRequest request) {
        log.debug("Refresh token method is called");
        return ResponseEntity.ok(authenticationService.refreshToken(request));
    }

    @PostMapping("/sign-out")
    public ResponseEntity<String> logout(@RequestParam String email) throws AuthenticationException {
        log.debug("SignOut method is called");
        if (!AuthUtil.checkUser(email)) {
            throw new AuthenticationException(HttpStatus.BAD_REQUEST,"User not logged!");
        }
        AuthUtil.removeUser(email);
        return ResponseEntity.ok("User logged out!");
    }

    @GetMapping("/forgotPassword")
    public ResponseEntity<Integer> getOtp(@RequestParam String email){
        log.debug("Get Otp method is called");
        Integer rn = AuthUtil.addUserOtp(email);
        return ResponseEntity.ok(rn);
    }

    @PostMapping("/forgotPassword")
    public ResponseEntity<String> checkOtp(@RequestParam String email,@RequestParam Integer otp){
        log.debug("Verify Otp method is called");
        if(AuthUtil.getUserOtp(email).equals(otp))
            return ResponseEntity.ok("Otp verified");
        return ResponseEntity.status(403).body("Otp not valid or Otp doesn't exist!");
    }
}
