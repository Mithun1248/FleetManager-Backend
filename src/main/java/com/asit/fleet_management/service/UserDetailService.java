package com.asit.fleet_management.service;

import com.asit.fleet_management.dto.UserDetailDto;
import com.asit.fleet_management.exception.AuthenticationException;
import com.asit.fleet_management.exception.NotFoundException;
import com.asit.fleet_management.model.UserDetail;
import com.asit.fleet_management.repository.UserDetailRepo;
import com.asit.fleet_management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@Slf4j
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
        return UserDetailDto.convertDbToDto(userDetailRepo.save(userDetail));
    }

    public byte[] getProfileImage(String email) {
        UserDetail userDetail = userDetailRepo.findByUser(email)
                .orElseThrow(()-> new AuthenticationException(HttpStatus.NO_CONTENT
                ,"User details doesn't exists"));
        if(userDetail.getProfileImage()==null){
            throw new NotFoundException(HttpStatus.NOT_FOUND, "image not exist");
        }
        return userDetail.getProfileImage();
    }

    public UserDetailDto updateUserDetails(UserDetailDto userDetail) {
        log.info("user detail {}", userDetail);
        UserDetail user = userDetailRepo.findByUser(userDetail.getEmail())
                .orElseThrow(()->new AuthenticationException(HttpStatus.BAD_REQUEST,"User not present"));
        user.setAddress(userDetail.getLocation());
        user.setContact(userDetail.getContact());
        user.setAge(userDetail.getAge());
        user.setGender(userDetail.getGender());
        user.getUser().setFirstName(userDetail.getFirstName());
        user.getUser().setLastName(userDetail.getLastName());
        return UserDetailDto.convertDbToDto(userDetailRepo.save(user));
    }

    public UserDetailDto getUserDetails(String email){
        UserDetail user = userDetailRepo.findByUser(email)
                .orElseThrow( () ->
                        new AuthenticationException(HttpStatus.BAD_REQUEST,"User doesn't exists"));
        return UserDetailDto.convertDbToDto(user);
    }
}
