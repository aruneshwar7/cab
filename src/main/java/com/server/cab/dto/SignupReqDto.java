package com.server.cab.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignupReqDto {
    private String fullName;
    private String email;
    private String phone;
    private String password;
}
