package com.asit.fleet_management.service;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.exception.UserNotFoundException;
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
                .orElseThrow(() -> new UserNotFoundException(HttpStatus.BAD_REQUEST,"User not present"));
        userDetail.setProfileImage(image);
        userDetailRepo.save(userDetail);

        return UserDetailDto.builder()
                .address(userDetail.getAddress())
                .phNo(userDetail.getPhNo())
                .firstName(userDetail.getUser().getFirstName())
                .lastName(userDetail.getUser().getLastName())
                .email(userDetail.getUser().getEmail())
                .build();
    }

    public byte[] getProfileImage(String email) {
        UserDetail userDetail = userDetailRepo.findByUser(email)
                .orElseThrow(()-> new UserNotFoundException(HttpStatus.NO_CONTENT
                ,"User details doesn't exists"));
        return userDetail.getProfileImage();
    }

    public UserDetailDto updateUserDetails(UserDetailDto userDetail) {
        UserDetail user = userDetailRepo.findByUser(userDetail.getEmail())
                .orElseThrow(()->new UserNotFoundException(HttpStatus.BAD_REQUEST,"User not present"));
        user.setAddress(userDetail.getAddress());
        user.setPhNo(userDetail.getPhNo());
        user.getUser().setEmail(userDetail.getEmail());
        user.getUser().setFirstName(userDetail.getFirstName());
        user.getUser().setLastName(userDetail.getLastName());
        userDetailRepo.save(user);
        return UserDetailDto.builder()
                .address(user.getAddress())
                .phNo(user.getPhNo())
                .firstName(user.getUser().getFirstName())
                .lastName(user.getUser().getLastName())
                .email(user.getUser().getEmail())
                .build();
    }

    public UserDetailDto getUserDetails(String email){
        UserDetail user = userDetailRepo.findByUser(email)
                .orElseThrow( () ->
                        new UserNotFoundException(HttpStatus.BAD_REQUEST,"User doesn't exists"));
        return UserDetailDto.builder()
                .address(user.getAddress())
                .phNo(user.getPhNo())
                .firstName(user.getUser().getFirstName())
                .lastName(user.getUser().getLastName())
                .email(user.getUser().getEmail())
                .build();
    }
}
