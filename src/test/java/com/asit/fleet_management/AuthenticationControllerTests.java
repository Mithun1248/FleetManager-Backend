package com.asit.fleet_management;

import com.asit.fleet_management.controller.AuthenticationController;
import com.asit.fleet_management.dto.*;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.service.AuthenticationService;
import com.asit.fleet_management.util.AuthUtil;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import static org.junit.jupiter.api.Assertions.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class AuthenticationControllerTests {

    @Mock
    private AuthenticationService authenticationService;

    MockedStatic<AuthUtil> mockAuthUtil;

    @InjectMocks
    private AuthenticationController authenticationController;

    @BeforeEach
    public void setup() {
        mockAuthUtil = Mockito.mockStatic(AuthUtil.class);
        MockitoAnnotations.openMocks(this);
    }

    @AfterEach
    public void destruct(){
        mockAuthUtil.close();
    }

    @Test
    void signUpTest(){
        SignUpResponse response = SignUpResponse.builder()
                .email("test@gmail.com")
                .name("Tester")
                .build();
        SignUpRequest request = new SignUpRequest();
        when(authenticationService.signUp(any(SignUpRequest.class))).thenReturn(response);
        ResponseEntity<SignUpResponse> responseEntity = authenticationController
                .signUp(request);
        assertTrue(responseEntity.getBody().getEmail().contains("test@gmail.com"));
        assertTrue(responseEntity.getBody().getName().contains("Tester"));
    }

    @Test
    void signInTest(){
        JwtAuthenticationResponse jwtResponse = new JwtAuthenticationResponse();
        jwtResponse.setRefreshToken("RefreshToken");
        jwtResponse.setToken("Token");
        SignInRequest request = new SignInRequest();
        when(authenticationService.signIn(any(SignInRequest.class))).thenReturn(jwtResponse);
        ResponseEntity<JwtAuthenticationResponse> responseEntity = authenticationController
                .signIn(request);
        assertTrue(responseEntity.getBody().getToken().contains("Token"));
        assertTrue(responseEntity.getBody().getRefreshToken().contains("RefreshToken"));
    }

    @Test
    void refreshTest(){
        RefreshTokenRequest request = new RefreshTokenRequest();
        JwtAuthenticationResponse jwtResponse = new JwtAuthenticationResponse();
        jwtResponse.setRefreshToken("RefreshToken");
        jwtResponse.setToken("Token");
        when(authenticationService.refreshToken(any(RefreshTokenRequest.class))).thenReturn(jwtResponse);
        ResponseEntity<JwtAuthenticationResponse> responseEntity = authenticationController
                .refresh(request);
        assertTrue(responseEntity.getBody().getToken().contains("Token"));
        assertTrue(responseEntity.getBody().getRefreshToken().contains("RefreshToken"));

    }

    @Test
    void signOutFailedTest(){
        String email = "test@gmail.com";
        mockAuthUtil.when(()->AuthUtil.checkUser(anyString())).thenReturn(false);
        mockAuthUtil.when(()->AuthUtil.removeUser(anyString())).thenReturn(true);
        AuthenticationException exception = assertThrows(
                AuthenticationException.class,
                () -> authenticationController.logout(email)
        );
        assertEquals("User not logged!",exception.getMessage());
        assertEquals(HttpStatus.BAD_REQUEST,exception.getHttpCode());
    }

    @Test
    void signOutTest(){
        String email = "test@gmail.com";
        mockAuthUtil.when(()->AuthUtil.checkUser(anyString())).thenReturn(true);
        mockAuthUtil.when(()->AuthUtil.removeUser(anyString())).thenReturn(true);
        ResponseEntity<String> response = authenticationController.logout(email);
        assertEquals("User logged out!",response.getBody());
        assertEquals(HttpStatus.OK,response.getStatusCode());
    }

    @Test
    void getOtpTest(){
        String email = "test@gmail.com";
        mockAuthUtil.when(()->AuthUtil.addUserOtp(anyString())).thenReturn(123456);
        ResponseEntity<Integer> response = authenticationController.getOtp(email);
        assertEquals(123456,response.getBody());
    }

    @Test
    void checkOtpTest(){
        Integer otp = 123456;
        String email = "test@gmail.com";
        mockAuthUtil.when(()->AuthUtil.getUserOtp(anyString())).thenReturn(otp);
        ResponseEntity<String> response = authenticationController.checkOtp(email,otp);
        assertEquals("Otp verified",response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void checkOtpFailedTest(){
        Integer otp = 123456;
        String email = "test@gmail.com";
        mockAuthUtil.when(()->AuthUtil.getUserOtp(anyString())).thenReturn(123);
        ResponseEntity<String> response = authenticationController.checkOtp(email,otp);
        assertEquals("Otp not valid or Otp doesn't exist!",response.getBody());
        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
    }
}
