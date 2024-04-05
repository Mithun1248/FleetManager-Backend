package com.asit.fleet_management.security;

import com.asit.fleet_management.controller.AdminController;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.exception.UserControlerAdvice;
import io.jsonwebtoken.ExpiredJwtException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ExceptionHandlerTest {

    private MockMvc mockMvc;

    @Mock
    AdminController adminController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(adminController)
                .setControllerAdvice(new UserControlerAdvice())
                .build();
    }

    @Test
    void authenticationException() throws Exception {
        Mockito.when(adminController.getUserList())
                .thenThrow(new AuthenticationException(HttpStatus.BAD_REQUEST,"Some error!"));
        mockMvc.perform(get("/api/v1/admin/users"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Some error!"));
    }

    @Test
    void badCredentialsException() throws Exception {
        Mockito.when(adminController.getUserList())
                .thenThrow(new BadCredentialsException("Some error!"));
        mockMvc.perform(get("/api/v1/admin/users"))
                .andExpect(status().is(401))
                .andExpect(content().string("Some error!"));
    }

    @Test
    void expiredJwtException() throws Exception {
        Mockito.when(adminController.getUserList())
                .thenThrow(ExpiredJwtException.class);
        mockMvc.perform(get("/api/v1/admin/users"))
                .andExpect(status().is(403))
                .andExpect(content().string("Jwt token expired!"));
    }
}
