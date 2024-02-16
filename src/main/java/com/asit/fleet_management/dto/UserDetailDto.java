package com.asit.fleet_management.dto;

import com.asit.fleet_management.model.UserDetail;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
public class UserDetailDto {
    private String email;
    private String firstName;
    private String lastName;
    private String address;
    private String phNo;
}
