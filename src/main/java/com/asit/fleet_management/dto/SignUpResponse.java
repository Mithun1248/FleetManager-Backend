package com.asit.fleet_management.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SignUpResponse{
    private String email;
    private String name;
}
