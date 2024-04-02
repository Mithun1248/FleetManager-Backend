package com.asit.fleet_management.service;

import com.asit.fleet_management.model.User;
import com.asit.fleet_management.security.JwtService;
import com.asit.fleet_management.security.Role;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Date;
import java.util.HashMap;
import java.util.Set;

class JwtServiceTest {

    @InjectMocks
    private JwtService jwtService;

    @BeforeEach
    public void setup(){
        MockitoAnnotations.openMocks(this);
    }

    String token(){
        User user = new User();
        user.setEmail("test@gmail.com");
        user.setRoles(Set.of(Role.USER,Role.ADMIN));
        UserDetails userDetail = user;
        return jwtService.generateToken(userDetail);
    }

    @Test
    void generateToken(){
        User user = new User();
        user.setEmail("test@gmail.com");
        user.setRoles(Set.of(Role.USER,Role.ADMIN));
        UserDetails userDetail = user;
        String jwt = jwtService.generateToken(userDetail);
        Assertions.assertNotNull(jwt);
    }

    @Test
    void generateRefreshToken(){
        User user = new User();
        user.setEmail("test@gmail.com");
        user.setRoles(Set.of(Role.USER,Role.ADMIN));
        UserDetails userDetail = user;
        String refresh = jwtService.generateRefreshToken(new HashMap<>(),userDetail);
        Assertions.assertNotNull(refresh);
    }

    @Test
    void extractUserName(){
        String token = token();
        String result = jwtService.extractUsername(token);
        Assertions.assertEquals("test@gmail.com",result);
    }

    @Test
    void extractExpiration(){
        Date result = jwtService.extractExpiration(token());
        Assertions.assertNotNull(result);
    }

    @Test
    void validateToken(){
        User user = new User();
        user.setEmail("test@gmail.com");
        UserDetails userDetail = user;
        Boolean result = jwtService.validateToken(token(),userDetail);
        Assertions.assertTrue(result);
    }


}
