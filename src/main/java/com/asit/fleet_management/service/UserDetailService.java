package com.asit.fleet_management.service;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.model.User;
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
        byte[] image = file.getBytes();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AuthenticationException(HttpStatus.BAD_REQUEST,"User not present"));
        UserDetail userDetail = userDetailRepo.findByUser(email)
                .orElseGet(() -> {
                    UserDetail userDetail1 = new UserDetail();
                    userDetail1.setProfileImage(image);
                    userDetail1.setUser(user);
                    return userDetailRepo.save(userDetail1);
                });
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
                .orElseThrow(()-> new AuthenticationException(HttpStatus.NO_CONTENT
                ,"User details doesn't exists"));
        return userDetail.getProfileImage();
    }

    public UserDetailDto updateUserDetails(UserDetailDto userDetail) {
        UserDetail user = userDetailRepo.findByUser(userDetail.getEmail())
                .orElseThrow(()->new AuthenticationException(HttpStatus.BAD_REQUEST,"User not present"));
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
}
