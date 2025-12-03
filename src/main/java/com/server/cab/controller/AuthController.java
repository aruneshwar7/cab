package com.server.cab.controller;

import com.server.cab.dto.LoginReqDto;
import com.server.cab.dto.LoginResDto;
import com.server.cab.dto.SignupReqDto;
import com.server.cab.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public String signup(@RequestBody SignupReqDto dto) {
        authService.signup(dto);
        return "User created";
    }

    @PostMapping("/login")
    public LoginResDto login(@RequestBody LoginReqDto loginReqDto) {
       return authService.login(loginReqDto);
    }
}
