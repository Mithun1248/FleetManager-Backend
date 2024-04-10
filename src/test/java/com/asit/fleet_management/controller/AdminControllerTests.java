package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.model.UserDetail;
import com.asit.fleet_management.repository.UserRepository;
import com.asit.fleet_management.security.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class AdminControllerTests {

    @Mock
    private UserRepository userRepository;
   
    @InjectMocks
    private AdminController adminController;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testDeleteUserSuccess() {
       when(userRepository.deleteByEmail("test@gmail.com")).thenReturn(1);
        ResponseEntity<String> responseEntity =
                adminController.deleteUser("test@gmail.com");
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals("User deleted", responseEntity.getBody());
    }

    @Test
    void testDeleteUserFailed() {
        when(userRepository.deleteByEmail(anyString())).thenReturn(0);
        ResponseEntity<String> responseEntity =
                adminController.deleteUser("test@gmail.com");
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals("User not exist!", responseEntity.getBody());
    }

    @Test
    void testUpdateRole(){
        User user = new User();
        user.setEmail("test@gmail.com");
        user.setFirstName("Tester");
        Set<Role> roles = new HashSet<>();
        roles.add(Role.USER);
        user.setRoles(roles);
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));
        ResponseEntity<String> responseEntity =
                adminController.updateRole("test@gmail.com","admin");
        assertEquals(HttpStatus.OK,responseEntity.getStatusCode());
        assertEquals("User role updated!",responseEntity.getBody());
        Optional<User> updatedUserOptional = userRepository.findByEmail("test@gmail.com");
        assertTrue(updatedUserOptional.isPresent());
        User updatedUser = updatedUserOptional.get();
        assertTrue(updatedUser.getRoles().contains(Role.USER));
        assertTrue(updatedUser.getRoles().contains(Role.ADMIN));
        assertThrows(IllegalArgumentException.class,() ->
            adminController.updateRole("test@gmail.com","ddmin"));
    }

    @Test
    void testUpdateRoleFailure(){
        when(userRepository.findByEmail(anyString()))
                .thenThrow(new AuthenticationException(HttpStatus.BAD_REQUEST,"User not found!"));
        AuthenticationException exception = assertThrows(AuthenticationException.class, () ->
                adminController.updateRole("test@gmail.com", "admin"));
        assertEquals(HttpStatus.BAD_REQUEST,exception.getHttpCode());
        assertEquals("User not found!",exception.getMessage());
    }

    @Test
    void testGetUsers(){
        User user = new User();
        user.setEmail("test@gmail.com");
        user.setFirstName("Tester");
        UserDetail userDetail = new UserDetail();
        userDetail.setAge(10);
        userDetail.setGender("Female");
        userDetail.setAddress("Bangalore");
        userDetail.setContact("12345");
        user.setUserDetail(userDetail);
        when(userRepository.findAll()).thenReturn(Collections.singletonList(user));
        List<UserDetailDto> response = adminController.getUserList();
        assertEquals(1,response.size());
        assertEquals("test@gmail.com",response.get(0).getEmail());
    }
}
