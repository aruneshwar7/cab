package com.server.cab.dto;

import lombok.Data;

@Data
public class UserResDto {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String role;
}
