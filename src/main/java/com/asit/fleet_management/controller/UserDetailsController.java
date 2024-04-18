package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.service.UserDetailService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
@SecurityRequirement(name = "JwtSecurity")
@Slf4j
public class UserDetailsController {

    private final UserDetailService userDetailService;

    @PostMapping(value = "/image")
    public ResponseEntity<UserDetailDto> saveImage(@RequestParam MultipartFile file,
                                                @RequestParam String email) throws IOException {
        log.debug("Save image method is called");
        return ResponseEntity.ok(userDetailService.updateProfile(file,email));
    }

    @GetMapping(value = "/image",produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getProfile(@RequestParam String email){
        log.debug("Get profile method is called");
        return ResponseEntity
                .ok(userDetailService.getProfileImage(email));
    }

    @PostMapping(value = "/update")
    public ResponseEntity<UserDetailDto> updateUserDetails(@RequestBody UserDetailDto userDetailDto){
        log.debug("Update user details method iss called");
        return ResponseEntity.ok(userDetailService.updateUserDetails(userDetailDto));
    }

    @GetMapping(value = "/user")
    public ResponseEntity<UserDetailDto> getUserDetail(@RequestParam String email){
        log.debug("Get user detail method is called");
        UserDetailDto user = userDetailService.getUserDetails(email);
        return ResponseEntity.ok(user);
    }
}