package com.asit.fleet_management.dto;

import com.asit.fleet_management.model.UserDetail;
import lombok.Data;

@Data
public class UserDetailDto {
    private String email;
    private String firstName;
    private String lastName;
    private String address;
    private String phNo;

    public UserDetailDto(UserDetail userDetail){
        this.email=userDetail.getUser().getEmail();
        this.firstName=userDetail.getUser().getFirstName();
        this.lastName=userDetail.getUser().getLastName();
        this.address=userDetail.getAddress();
        this.phNo= userDetail.getPhNo();
    }
}
