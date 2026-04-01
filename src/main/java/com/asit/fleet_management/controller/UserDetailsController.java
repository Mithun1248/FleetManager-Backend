package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.service.UserDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "User Profiles", description = "Operations for managing profile images and personal user metadata")
public class UserDetailsController {

    private final UserDetailService userDetailService;

    @Operation(
            summary = "Upload Profile Image",
            description = "Uploads a profile picture for a specific user. Expects a multipart form-data request."
    )
    @PostMapping(value = "/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UserDetailDto> saveImage(
            @Parameter(description = "The image file (JPG/PNG)") @RequestParam MultipartFile file,
            @Parameter(description = "User's email address") @RequestParam String email) throws IOException {
        log.debug("Save image method is called for: {}", email);
        return ResponseEntity.ok(userDetailService.updateProfile(file, email));
    }

    @Operation(
            summary = "Download Profile Image",
            description = "Retrieves the raw byte array of the profile picture to be rendered in the browser."
    )
    @GetMapping(value = "/image", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getProfile(@RequestParam String email){
        log.debug("Get profile method is called for: {}", email);
        return ResponseEntity.ok(userDetailService.getProfileImage(email));
    }

    @Operation(summary = "Update Metadata", description = "Updates textual user details like name or address.")
    @PostMapping(value = "/update")
    public ResponseEntity<UserDetailDto> updateUserDetails(@RequestBody UserDetailDto userDetailDto){
        return ResponseEntity.ok(userDetailService.updateUserDetails(userDetailDto));
    }

    @Operation(summary = "Fetch Profile Data", description = "Returns the UserDetailDto containing all non-binary profile info.")
    @GetMapping(value = "/user")
    public ResponseEntity<UserDetailDto> getUserDetail(@RequestParam String email){
        return ResponseEntity.ok(userDetailService.getUserDetails(email));
    }
}