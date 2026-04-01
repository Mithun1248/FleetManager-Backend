package com.asit.fleet_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "User Profile", description = "Endpoints for general user-level interactions and status checks")
public class UserController {

    @Operation(
            summary = "User Connectivity Check",
            description = "A simple heartbeat endpoint to verify the user-specific API path is reachable."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully reached the User Controller")
    })
    @GetMapping
    public ResponseEntity<String> sayHello() {
        log.debug("User controller method is called");
        return ResponseEntity.ok("Hi user");
    }
}
