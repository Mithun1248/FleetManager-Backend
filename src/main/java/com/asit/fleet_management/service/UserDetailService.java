package com.asit.fleet_management.service;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.UserDetail;
import com.asit.fleet_management.repository.UserDetailRepo;
import com.asit.fleet_management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class UserDetailService {

    private final UserDetailRepo userDetailRepo;

    private final UserRepository userRepository;

    public UserDetailDto updateProfile(MultipartFile file,String email) throws IOException {
        if(file.isEmpty() || !file.getContentType().contains("image")){
            throw new AuthenticationException(HttpStatus
                    .valueOf(422),"File is empty/File format mismatch!");
        }
        byte[] image = file.getBytes();
        UserDetail userDetail = userDetailRepo.findByUser(email)
                .orElseThrow(() -> new AuthenticationException(HttpStatus.BAD_REQUEST,"User not present"));
        userDetail.setProfileImage(image);
        userDetailRepo.save(userDetail);

        return UserDetailDto.builder()
                .location(userDetail.getAddress())
                .contact(userDetail.getContact())
                .firstName(userDetail.getUser().getFirstName())
                .lastName(userDetail.getUser().getLastName())
                .email(userDetail.getUser().getEmail())
                .build();
    }

    public byte[] getProfileImage(String email) {
        UserDetail userDetail = userDetailRepo.findByUser(email)
                .orElseThrow(()-> new AuthenticationException(HttpStatus.NO_CONTENT
                ,"User details doesn't exists"));
        return userDetail.getProfileImage();
    }

    public UserDetailDto updateUserDetails(UserDetailDto userDetail) {
        UserDetail user = userDetailRepo.findByUser(userDetail.getEmail())
                .orElseThrow(()->new AuthenticationException(HttpStatus.BAD_REQUEST,"User not present"));
        user.setAddress(userDetail.getLocation());
        user.setContact(userDetail.getContact());
        user.getUser().setEmail(userDetail.getEmail());
        user.getUser().setFirstName(userDetail.getFirstName());
        user.getUser().setLastName(userDetail.getLastName());
        userDetailRepo.save(user);
        return UserDetailDto.builder()
                .location(user.getAddress())
                .contact(user.getContact())
                .firstName(user.getUser().getFirstName())
                .lastName(user.getUser().getLastName())
                .email(user.getUser().getEmail())
                .build();
    }

    public UserDetailDto getUserDetails(String email){
//        userDetailRepo.findByAddress();
        UserDetail user = userDetailRepo.findByUser(email)
                .orElseThrow( () ->
                        new AuthenticationException(HttpStatus.BAD_REQUEST,"User doesn't exists"));
        return UserDetailDto.builder()
                .location(user.getAddress())
                .contact(user.getContact())
                .firstName(user.getUser().getFirstName())
                .lastName(user.getUser().getLastName())
                .email(user.getUser().getEmail())
                .build();
    }
}
