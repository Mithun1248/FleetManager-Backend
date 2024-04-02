package com.asit.fleet_management.service;

import com.asit.fleet_management.dto.*;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.model.UserDetail;
import com.asit.fleet_management.repository.UserDetailRepo;
import com.asit.fleet_management.repository.UserRepository;
import com.asit.fleet_management.security.JwtService;
import com.asit.fleet_management.security.Role;
import com.asit.fleet_management.util.AuthUtil;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

import static org.mockito.ArgumentMatchers.*;

class AuthenticationsServiceTest {

    @InjectMocks
    private AuthenticationService authenticationService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserDetailRepo userDetailRepo;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    MockedStatic<AuthUtil> authUtil;

    @BeforeEach
    public void setup(){
        authUtil = Mockito.mockStatic(AuthUtil.class);
        MockitoAnnotations.openMocks(this);
    }

    @AfterEach
    public void destroy(){
        authUtil.close();
    }

    @Test
    void signUp(){
        SignUpRequest signUpRequest = new SignUpRequest();
        signUpRequest.setEmail("test@gmail.com");
        signUpRequest.setFirstName("Test");
        signUpRequest.setLastName("T");
        signUpRequest.setPassword("12345");
        User user = new User();
        user.setRoles(Set.of(Role.USER));
        user.setEmail(signUpRequest.getEmail());
        user.setFirstName(signUpRequest.getFirstName());
        UserDetail userDetail = new UserDetail();
        userDetail.setUser(user);
        Mockito.when(userRepository.save(any(User.class))).thenReturn(user);
        Mockito.when(userDetailRepo.save(any(UserDetail.class))).thenReturn(userDetail);
        Mockito.when(passwordEncoder.encode(anyString())).thenReturn("SecuredPassword");
        SignUpResponse response = authenticationService.signUp(signUpRequest);
        Mockito.verify(userDetailRepo,Mockito.times(1))
                .save(any(UserDetail.class));
        Mockito.verify(userRepository,Mockito.times(1))
                .save(any(User.class));
        Assertions.assertNotNull(response);
        Assertions.assertEquals(signUpRequest.getEmail(),response.getEmail());
    }

    @Test
    void signUpFail(){
        SignUpRequest signUpRequest = new SignUpRequest();
        Mockito.when(userRepository.save(any(User.class)))
                .thenThrow(new DataIntegrityViolationException("Duplicate Data"));
        Assertions.assertThrows(
                AuthenticationException.class,
                () -> authenticationService.signUp(signUpRequest)
        );
    }

    @Test
    void signIn(){
        SignInRequest signInRequest = new SignInRequest();
        signInRequest.setEmail("mks@gmail.com");
        signInRequest.setPassword("12345");
        User user = new User();
        user.setPassword(signInRequest.getPassword());
        user.setEmail(signInRequest.getEmail());
        UserDetails userDetails = user;
        Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails,signInRequest.getPassword());
        Mockito.when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);
        Mockito.when(jwtService.generateToken(any(UserDetails.class))).thenReturn("Token");
        Mockito.when(jwtService.generateRefreshToken(anyMap(),any(UserDetails.class))).thenReturn("Refresh Token");
        authUtil.when(()->AuthUtil.addUser(user.getEmail())).thenReturn(false);
        JwtAuthenticationResponse response = authenticationService.signIn(signInRequest);
        Assertions.assertEquals("Token",response.getToken());
        Assertions.assertEquals("Refresh Token",response.getRefreshToken());
    }

    @Test
    void refreshToken(){
        RefreshTokenRequest request = new RefreshTokenRequest();
        String token = "Token";
        String email = "test@gmail.com";
        request.setToken(token);
        User user = new User();
        user.setEmail(email);
        Mockito.when(jwtService.extractUsername(token)).thenReturn(email);
        Mockito.when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        Mockito.when(jwtService.validateToken(anyString(),any(User.class)))
                .thenReturn(true);
        Mockito.when(jwtService.generateToken(any(User.class))).thenReturn(token);
        JwtAuthenticationResponse response = authenticationService.refreshToken(request);
        Assertions.assertNotNull(response.getToken());
    }

    @Test
    void failedRefreshToken(){
        RefreshTokenRequest request = new RefreshTokenRequest();
        String token = "Token";
        String email = "test@gmail.com";
        request.setToken(token);
        User user = new User();
        user.setEmail(email);
        Mockito.when(jwtService.extractUsername(token)).thenReturn(email);
        Mockito.when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        Mockito.when(jwtService.validateToken(anyString(),any(User.class)))
                .thenReturn(false);
        JwtAuthenticationResponse response = authenticationService.refreshToken(request);
        Assertions.assertNull(response);
    }
}
