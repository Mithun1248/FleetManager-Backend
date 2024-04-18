package com.asit.fleet_management.service;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.User;
import com.asit.fleet_management.model.UserDetail;
import com.asit.fleet_management.repository.UserDetailRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockMultipartFile;

import java.io.IOException;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;

class UserDetailServiceTest {

    @InjectMocks
    private UserDetailService userDetailService;

    @Mock
    private UserDetailRepo userDetailRepo;

    @BeforeEach
    public void setup(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void updateProfile() throws IOException {
        String email = "test@gmail.com";
        UserDetail userDetail = new UserDetail();
        User user = new User();
        userDetail.setAddress("Bangalore");
        userDetail.setContact("Number");
        userDetail.setUser(user);
        userDetail.setGender("Female");
        userDetail.setAge(11);
        user.setEmail(email);
        user.setFirstName("Tester");
        user.setLastName("T");
        MockMultipartFile file = new MockMultipartFile("file","image.jpg","image/jpeg","Image file!".getBytes());
        Mockito.when(userDetailRepo.findByUser(anyString())).thenReturn(Optional.of(userDetail));
        Mockito.when(userDetailRepo.save(any(UserDetail.class))).thenReturn(userDetail);
        UserDetailDto response = userDetailService.updateProfile(file,email);
        Mockito.verify(userDetailRepo,Mockito.times(1)).save(any(UserDetail.class));
        Mockito.verify(userDetailRepo,Mockito.times(1)).findByUser(anyString());
        Assertions.assertEquals(userDetail.getUser().getEmail(),response.getEmail());
        Assertions.assertEquals(userDetail.getContact(),response.getContact());
        MockMultipartFile file1 = new MockMultipartFile("file","image.jpg","application/json","Image file!".getBytes());;
        AuthenticationException exception = Assertions.assertThrows(AuthenticationException.class,
                ()->userDetailService.updateProfile(file1,email));
        Assertions.assertEquals(HttpStatus.valueOf(422),exception.getHttpCode());
    }

    @Test
    void getProfileImage(){
        String email = "test@gmail.com";
        UserDetail userDetail = new UserDetail();
        userDetail.setProfileImage("Image file!".getBytes());
        Mockito.when(userDetailRepo.findByUser(anyString())).thenReturn(Optional.of(userDetail));
        byte[] response = userDetailService.getProfileImage(email);
        Mockito.verify(userDetailRepo,Mockito.times(1)).findByUser(anyString());
        Assertions.assertEquals(userDetail.getProfileImage(),response);
        Mockito.when(userDetailRepo.findByUser(anyString()))
                .thenReturn(Optional.empty());
        AuthenticationException exception = Assertions.assertThrows(AuthenticationException.class,
                ()->userDetailService.getProfileImage(email));
        Assertions.assertEquals("User details doesn't exists",exception.getMessage());
    }

    @Test
    void updateUserDetails(){
        String email = "test@gmail.com";
        UserDetail userDetail = new UserDetail();
        User user = new User();
        user.setEmail(email);
        userDetail.setUser(user);
        UserDetailDto request = UserDetailDto.builder()
                        .location("Bangalore").contact("12345").email(email).firstName("Tester")
                .lastName("T").build();
        Mockito.when(userDetailRepo.findByUser(anyString())).thenReturn(Optional.of(userDetail));
        Mockito.when(userDetailRepo.save(any(UserDetail.class))).thenReturn(userDetail);
        UserDetailDto userDetailDto = userDetailService.updateUserDetails(request);
        Mockito.verify(userDetailRepo,Mockito.times(1)).findByUser(anyString());
        Mockito.verify(userDetailRepo,Mockito.times(1)).save(any(UserDetail.class));
        Assertions.assertEquals(userDetailDto,request);
        Mockito.when(userDetailRepo.findByUser(anyString())).thenReturn(Optional.empty());
        Assertions.assertThrows(AuthenticationException.class,
                ()->userDetailService.updateUserDetails(request));
    }

    @Test
    void getUserDetails(){
        UserDetail userDetail = new UserDetail();
        User user = new User();
        userDetail.setAddress("bangalore");
        userDetail.setContact("12345");
        userDetail.setUser(user);
        userDetail.setAge(20);
        userDetail.setGender("Male");
        user.setEmail("test@gmail.com");
        user.setFirstName("Tester");
        user.setLastName("T");
        Mockito.when(userDetailRepo.findByUser(anyString())).thenReturn(Optional.of(userDetail));
        UserDetailDto response = userDetailService.getUserDetails(user.getEmail());
        Assertions.assertEquals(user.getEmail(),response.getEmail());
        Assertions.assertEquals(user.getFirstName(),response.getFirstName());
        Mockito.when(userDetailRepo.findByUser(anyString())).thenReturn(Optional.empty());
        Assertions.assertThrows(AuthenticationException.class,
                ()->userDetailService.getUserDetails(user.getEmail()));
    }
}
