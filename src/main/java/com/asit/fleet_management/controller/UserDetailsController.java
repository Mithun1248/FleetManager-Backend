package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.service.UserDetailService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
@SecurityRequirement(name = "JwtSecurity")
public class UserDetailsController {

    private final UserDetailService userDetailService;

    @PostMapping(value = "/image")
    public ResponseEntity<UserDetailDto> saveImage(@RequestParam MultipartFile file,
                                                @RequestParam String email) throws IOException {
        return ResponseEntity.ok(userDetailService.updateProfile(file,email));
    }

    @GetMapping(value = "/image",produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getProfile(@RequestParam String email){
        return ResponseEntity
                .ok(userDetailService.getProfileImage(email));
    }

    @PostMapping(value = "/update")
    public ResponseEntity<UserDetailDto> updateUserDetails(@RequestBody UserDetailDto userDetailDto){
        return ResponseEntity.ok(userDetailService.updateUserDetails(userDetailDto));
    }

    @GetMapping(value = "/user")
    public ResponseEntity<UserDetailDto> getUserDetail(@RequestParam String email){
        UserDetailDto user = userDetailService.getUserDetails(email);
        return ResponseEntity.ok(user);
    }
}