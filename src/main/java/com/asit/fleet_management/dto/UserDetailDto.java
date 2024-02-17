package com.asit.fleet_management.dto;

import com.asit.fleet_management.model.User;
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
    private String address;
    private String phNo;
    private Set<Role> roles;

    public static UserDetailDto getUserDetailFromUser(User user){
        return UserDetailDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .address(user.getUserDetail().getAddress())
                .phNo(user.getUserDetail().getPhNo())
                .email(user.getEmail())
                .roles(user.getRoles())
                .build();
    }
}
