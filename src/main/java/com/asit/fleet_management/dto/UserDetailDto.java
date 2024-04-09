package com.asit.fleet_management.dto;

import com.asit.fleet_management.model.User;
import com.asit.fleet_management.model.UserDetail;
import com.asit.fleet_management.security.Role;
import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class UserDetailDto {
    private int id;
    private String email;
    private String firstName;
    private String lastName;
    private String gender;
    private int age;
    private String location;
    private String contact;
    private Set<Role> roles;

    public static UserDetailDto getUserDetailFromUser(User user){
        return UserDetailDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .gender(user.getUserDetail().getGender())
                .age(user.getUserDetail().getAge())
                .location(user.getUserDetail().getAddress())
                .contact(user.getUserDetail().getContact())
                .email(user.getEmail())
                .roles(user.getRoles())
                .build();
    }

    public static UserDetailDto convertDbToDto(UserDetail userDetail){
        return UserDetailDto.builder()
                .firstName(userDetail.getUser().getFirstName())
                .lastName(userDetail.getUser().getLastName())
                .email(userDetail.getUser().getEmail())
                .contact(userDetail.getContact())
                .gender(userDetail.getGender())
                .age(userDetail.getAge())
                .location(userDetail.getAddress())
                .build();
    }
}
