package com.asit.fleet_management.service;

import com.asit.fleet_management.model.User;
import com.asit.fleet_management.repository.UserRepository;
import com.asit.fleet_management.security.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyString;

class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @BeforeEach
    public void setup(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void loadByUserUsername(){
        User user = new User();
        user.setEmail("test@gmail.com");
        Mockito.when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));
        UserDetails response = userService.loadUserByUsername("test@gmail.com");
        Assertions.assertEquals(user.getEmail(),response.getUsername());
    }
}
