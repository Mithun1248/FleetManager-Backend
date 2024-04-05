package com.asit.fleet_management.controller;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.service.UserDetailService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;
import static org.mockito.ArgumentMatchers.any;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.anyString;

class UserDetailsControllerTest {

    @InjectMocks
    private UserDetailsController userDetailsController;

    @Mock
    private UserDetailService userDetailService;

    @BeforeEach
    public void setup(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void saveImage() throws IOException {
        MockMultipartFile mockFile = new MockMultipartFile("file", "mock-image.jpg",
                "image/jpeg", "Image file!".getBytes());
        String email = "test@gmail.com";
        UserDetailDto userDetailDto = UserDetailDto.builder()
                        .address("Bangalore").build();
        Mockito.when(userDetailService.updateProfile(mockFile,email)).thenReturn(userDetailDto);
        ResponseEntity<UserDetailDto> response = userDetailsController.saveImage(mockFile,email);
        Assertions.assertEquals(ResponseEntity.ok(userDetailDto),response);
    }

    @Test
    void getProfile(){
        String email = "test@gmail.com";
        byte[] result = "Image file!".getBytes();
        Mockito.when(userDetailService.getProfileImage(anyString())).thenReturn(result);
        ResponseEntity<byte[]> response = userDetailsController.getProfile(email);
        Assertions.assertEquals(ResponseEntity.ok(result),response);
    }

    @Test
    void updateUserDetails(){
        UserDetailDto userDetailDto = UserDetailDto.builder().build();
        Mockito.when(userDetailService.updateUserDetails(any(UserDetailDto.class)))
                .thenReturn(userDetailDto);
        ResponseEntity<UserDetailDto> response = userDetailsController.updateUserDetails(userDetailDto);
        Assertions.assertEquals(ResponseEntity.ok(userDetailDto),response);
    }

    @Test
    void getUserDetails(){
        String email = "test@gmail.com";
        UserDetailDto userDetailDto = UserDetailDto.builder().build();
        Mockito.when(userDetailService.getUserDetails(email)).thenReturn(userDetailDto);
        ResponseEntity<UserDetailDto> response = userDetailsController.getUserDetail(email);
        Assertions.assertEquals(ResponseEntity.ok(userDetailDto),response);
    }
}
